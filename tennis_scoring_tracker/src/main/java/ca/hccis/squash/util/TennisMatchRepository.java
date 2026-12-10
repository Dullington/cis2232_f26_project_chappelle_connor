package ca.hccis.squash.util;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TennisMatchRepository extends JpaRepository<TennisMatch, Integer> {
    List<TennisMatch> findByTournamentNameContainingIgnoreCase(String tournamentName);
}
