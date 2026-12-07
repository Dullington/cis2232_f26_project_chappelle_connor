package ca.hccis.squash.controllers;

import ca.hccis.squash.service.TennisApiService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ca.hccis.squash.models.api.TennisApiResponse;

@RestController
public class TennisApiTestController {

    private final TennisApiService tennisApiService;

    public TennisApiTestController(TennisApiService tennisApiService) {
        this.tennisApiService = tennisApiService;
    }

    @GetMapping(value = "/api-test/players",
            produces = "application/json")
    public TennisApiResponse testPlayerSearch(
            @RequestParam String search) throws Exception {
        return tennisApiService.searchPlayers(search);
    }
}