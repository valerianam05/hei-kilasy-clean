package hei.school;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;

public final class Grades {
    private static final BigDecimal GRADE_SCALE = new BigDecimal("20");

    private Grades() {
    }

    public static BigDecimal outOf20(BigDecimal rawPoints, BigDecimal maxPoints) {
        if (rawPoints == null || maxPoints == null) {
            throw new IllegalArgumentException("Raw points and maximum points are required");
        }
        if (maxPoints.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Maximum points must be positive");
        }
        return rawPoints.multiply(GRADE_SCALE)
                .divide(maxPoints, 1, RoundingMode.HALF_UP);
    }

    public static BigDecimal outOf20WithLatePenalty(
            BigDecimal rawPoints,
            BigDecimal maxPoints,
            LocalDate deadline,
            LocalDateTime submittedAt) {
        BigDecimal grade = outOf20(rawPoints, maxPoints);
        if (deadline == null || submittedAt == null) {
            return grade;
        }

        long minutesLate = Duration.between(deadline.plusDays(1).atStartOfDay(), submittedAt).toMinutes();
        long startedDaysLate = minutesLate <= 0 ? 0 : (minutesLate + 1439) / 1440;
        BigDecimal penalty = BigDecimal.valueOf(Math.min(startedDaysLate, 5))
                .multiply(new BigDecimal("0.1"));

        return grade.multiply(BigDecimal.ONE.subtract(penalty)).setScale(1, RoundingMode.HALF_UP);
    }
}
