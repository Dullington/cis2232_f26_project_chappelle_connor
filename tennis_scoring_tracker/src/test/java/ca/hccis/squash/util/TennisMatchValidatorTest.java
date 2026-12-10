package ca.hccis.squash.util;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class TennisMatchValidatorTest {
    @Test
    void isValidMatchDate_rejectsFutureAndInvalidDates() {
        TennisMatchValidator validator = new TennisMatchValidator();
        String tomorrow = LocalDate.now().plusDays(1).toString();

        assertFalse(validator.isValidMatchDate(tomorrow));
        assertFalse(validator.isValidMatchDate("not-a-date"));
        assertTrue(validator.isValidMatchDate(LocalDate.now().toString()));
    }
    @Test
    void isValidSetsPlayed_rejectsFewerSetsThanWon() {
        TennisMatchValidator validator = new TennisMatchValidator();

        assertTrue(validator.isValidSetsPlayed(3, 2, 1));
        assertFalse(validator.isValidSetsPlayed(2, 2, 1));
    }
}