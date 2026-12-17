package hei.school;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

class GradesTest {

    @Test
    void convertsPointsToGradeOutOf20() {
        BigDecimal grade = Grades.outOf20(new BigDecimal("27.5"), new BigDecimal("40"));

        assertEquals(new BigDecimal("13.8"), grade);
    }

    @Test
    void appliesTenPercentPerStartedLateDay() {
        BigDecimal grade = Grades.outOf20WithLatePenalty(
                new BigDecimal("20"),
                new BigDecimal("20"),
                LocalDate.of(2027, 1, 10),
                LocalDateTime.of(2027, 1, 12, 12, 0));

        assertEquals(new BigDecimal("16.0"), grade);
    }

    @Test
    void capsLatePenaltyAt50Percent() {
        BigDecimal grade = Grades.outOf20WithLatePenalty(
                new BigDecimal("20"),
                new BigDecimal("20"),
                LocalDate.of(2027, 1, 1),
                LocalDateTime.of(2027, 1, 20, 12, 0));

        assertEquals(new BigDecimal("10.0"), grade);
    }
}
