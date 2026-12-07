package ca.hccis.squash.controllers;

import ca.hccis.squash.service.TennisApiService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import ca.hccis.squash.models.api.TennisApiResponse;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PlayerSearchController {

    private final TennisApiService tennisApiService;

    public PlayerSearchController(TennisApiService tennisApiService) {
        this.tennisApiService = tennisApiService;
    }

    @GetMapping("/player-search")
    public String showPlayerSearch(
            @RequestParam(required = false) String search,
            Model model) throws Exception {

        if (search != null && !search.isBlank()) {

            TennisApiResponse response =
                    tennisApiService.searchPlayers(search);

            model.addAttribute("players", response.getData());
            model.addAttribute("search", search);
        }

        return "playerSearch";
    }
}