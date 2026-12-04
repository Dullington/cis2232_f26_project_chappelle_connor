package ca.hccis.squash.rest;

import ca.hccis.squash.util.TennisMatch;
import ca.hccis.squash.util.TennisMatchRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import java.time.LocalDateTime;

// Why does the Controller get to rest, but not me...
@RestController
@RequestMapping("/api/SquashSkillsService/v1/matches")
public class TennisMatchRestController {

    private final TennisMatchRepository repo;

    public TennisMatchRestController(TennisMatchRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public ResponseEntity<List<TennisMatch>> getAll() {

        List<TennisMatch> matches = repo.findAll();

        if (matches == null || matches.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(matches);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TennisMatch> getById(@PathVariable Integer id) {

        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {

        return repo.findById(id)
                .map(entity -> {
                    repo.delete(entity);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<TennisMatch> create(@Valid @RequestBody TennisMatch match) {
        match.setCreatedDateTime(LocalDateTime.now().toString());
        if (match.getPlayer1SetsWon() > match.getPlayer2SetsWon()) {
            match.setWinnerName(
                    match.getPlayer1FirstName() + " " +
                            match.getPlayer1LastName());
        } else if (match.getPlayer2SetsWon() > match.getPlayer1SetsWon()) {
            match.setWinnerName(
                    match.getPlayer2FirstName() + " " +
                            match.getPlayer2LastName());
        } else {
            match.setWinnerName("Incomplete");
        }
        TennisMatch savedMatch = repo.save(match);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedMatch);
    }
}