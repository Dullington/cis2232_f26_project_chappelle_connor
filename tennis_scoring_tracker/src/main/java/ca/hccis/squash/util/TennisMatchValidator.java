package ca.hccis.squash.util;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class TennisMatchValidator {
    public boolean isValidMatchDate(String date) {
        try {
            LocalDate matchDate = LocalDate.parse(date);
            return !matchDate.isAfter(LocalDate.now());
        } catch (DateTimeParseException e) {
            return false;
        }
    }
    public boolean isValidSetsPlayed(int setsPlayed,
                                     int player1SetsWon,
                                     int player2SetsWon) {

        return setsPlayed >= player1SetsWon + player2SetsWon;
    }
}
