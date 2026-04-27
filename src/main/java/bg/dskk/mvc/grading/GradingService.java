package bg.dskk.mvc.grading;

import org.springframework.stereotype.Service;

@Service
public class GradingService {
    public GradeResult calculate(StudentGradeForm form) {
        double examPercentage = (form.getPointsEarned() / form.getPointsMax()) * 100.0;
        examPercentage = clamp(examPercentage, 0.0, 100.0);

        double attendance = clamp(form.getAttendancePercentage(), 0.0, 100.0);

        double finalScore = 0.9 * examPercentage + 0.1 * attendance;
        finalScore = clamp(finalScore, 0.0, 100.0);

        int grade = gradeFromFinalScore(finalScore);
        String label = labelForGrade(grade);

        return new GradeResult(
                form.getStudentName(),
                round1(examPercentage),
                round1(attendance),
                round1(finalScore),
                grade,
                label
        );
    }

    private static int gradeFromFinalScore(double finalScore) {
        if (finalScore < 50.0) return 2;
        if (finalScore < 60.0) return 3;
        if (finalScore < 75.0) return 4;
        if (finalScore < 90.0) return 5;
        return 6;
    }

    private static String labelForGrade(int grade) {
        return switch (grade) {
            case 2 -> "Слаб";
            case 3 -> "Среден";
            case 4 -> "Добър";
            case 5 -> "Много добър";
            case 6 -> "Отличен";
            default -> "";
        };
    }

    private static double round1(double value) {
        return Math.round(value * 10.0) / 10.0;
    }

    private static double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }
}

