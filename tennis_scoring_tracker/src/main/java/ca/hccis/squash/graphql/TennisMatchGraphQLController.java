package ca.hccis.squash.graphql;

import ca.hccis.squash.util.TennisMatch;
import ca.hccis.squash.util.TennisMatchRepository;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.stereotype.Controller;
import java.util.List;
import java.time.LocalDateTime;

@Controller
public class TennisMatchGraphQLController {
    private final TennisMatchRepository repo;

    public TennisMatchGraphQLController(TennisMatchRepository repo) {
        this.repo = repo;
    }
    @QueryMapping
    public List<TennisMatch> getAllMatches() {
        return repo.findAll();
    }
    @MutationMapping
    public TennisMatch addMatch(@Argument("match") TennisMatch match) {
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
        return repo.save(match);
    }

}
