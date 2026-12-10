package ca.hccis.squash.util;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Controller responsible for managing tennis match operations.
 * Handles listing, creating, editing, and deleting matches.
 *
 * @author Connor Chappelle
 * @since 2026-12-09
 */
@Controller
@RequestMapping("/matches")
public class TennisMatchController {

    private final TennisMatchRepository tennisMatchRepository;
    private final TennisMatchValidator tennisMatchValidator =
            new TennisMatchValidator();
    /**
     * Creates the controller with the required repository.
     *
     * @param tennisMatchRepository repository used to access tennis match data
     */
    public TennisMatchController(TennisMatchRepository tennisMatchRepository) {
        this.tennisMatchRepository = tennisMatchRepository;
    }

    @GetMapping
    public String listMatches(
            @RequestParam(required = false) String tournament,
            Model model) {

        if (tournament == null || tournament.isBlank()) {
            model.addAttribute("matches", tennisMatchRepository.findAll());
        } else {
            model.addAttribute("matches",
                    tennisMatchRepository.findByTournamentNameContainingIgnoreCase(tournament));
        }

        model.addAttribute("tournament", tournament);
        return "matches";
    }

    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("tennisMatch", new TennisMatch());
        return "matchForm";
    }

    @PostMapping("/save")
    public String saveMatch(
            @Valid @ModelAttribute("tennisMatch") TennisMatch tennisMatch,
            BindingResult result) {
        if (result.hasErrors()) {
            return "matchForm";
        }
        if (!tennisMatchValidator.isValidMatchDate(tennisMatch.getMatchDate())) {
            result.rejectValue("matchDate", "invalid",
                    "Match date must be valid (yyyy-MM-dd) and cannot be in the future");
        }
        if (!tennisMatchValidator.isValidSetsPlayed(
                tennisMatch.getSetsPlayed(),
                tennisMatch.getPlayer1SetsWon(),
                tennisMatch.getPlayer2SetsWon())) {

            result.rejectValue("setsPlayed", "invalid",
                    "Sets played cannot be less than the total sets won");
        }

        if (result.hasErrors()) {
            return "matchForm";
        }

        // Preserve the original creation timestamp when updating a match.
        if (tennisMatch.getId() == null) {
            tennisMatch.setCreatedDateTime(LocalDateTime.now().toString());
        } else {
            TennisMatch existingMatch = tennisMatchRepository
                    .findById(tennisMatch.getId())
                    .orElseThrow(() -> new IllegalArgumentException("Invalid match ID"));

            tennisMatch.setCreatedDateTime(existingMatch.getCreatedDateTime());
        }

        // Determine the winner
        if (tennisMatch.getPlayer1SetsWon() > tennisMatch.getPlayer2SetsWon()) {
            tennisMatch.setWinnerName(
                    tennisMatch.getPlayer1FirstName() + " " +
                            tennisMatch.getPlayer1LastName());
        } else if (tennisMatch.getPlayer2SetsWon() > tennisMatch.getPlayer1SetsWon()) {
            tennisMatch.setWinnerName(
                    tennisMatch.getPlayer2FirstName() + " " +
                            tennisMatch.getPlayer2LastName());
        } else {
            tennisMatch.setWinnerName("Incomplete");
        }

        tennisMatchRepository.save(tennisMatch);

        return "redirect:/matches";
    }
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {

        TennisMatch tennisMatch = tennisMatchRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid match ID: " + id));

        model.addAttribute("tennisMatch", tennisMatch);

        return "matchForm";
    }
    @PostMapping("/delete/{id}")
    public String deleteMatch(@PathVariable Integer id) {

        tennisMatchRepository.deleteById(id);

        return "redirect:/matches";
    }
}