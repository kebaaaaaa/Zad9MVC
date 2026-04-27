package bg.dskk.mvc.grading;

public record GradeResult(
        String studentName,
        double examPercentage,
        double attendancePercentage,
        double finalScorePercentage,
        int grade,
        String gradeLabel
) {}

