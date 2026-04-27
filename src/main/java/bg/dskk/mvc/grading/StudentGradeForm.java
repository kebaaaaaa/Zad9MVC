package bg.dskk.mvc.grading;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public class StudentGradeForm {
    @NotBlank(message = "Моля, въведете име на студент.")
    private String studentName;

    @NotNull(message = "Моля, въведете получени точки.")
    @PositiveOrZero(message = "Получените точки трябва да са >= 0.")
    private Double pointsEarned;

    @NotNull(message = "Моля, въведете максимални точки.")
    @Positive(message = "Максималните точки трябва да са > 0.")
    private Double pointsMax;

    @NotNull(message = "Моля, въведете процент присъствие.")
    @Min(value = 0, message = "Присъствието трябва да е между 0 и 100.")
    @Max(value = 100, message = "Присъствието трябва да е между 0 и 100.")
    private Double attendancePercentage;

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public Double getPointsEarned() {
        return pointsEarned;
    }

    public void setPointsEarned(Double pointsEarned) {
        this.pointsEarned = pointsEarned;
    }

    public Double getPointsMax() {
        return pointsMax;
    }

    public void setPointsMax(Double pointsMax) {
        this.pointsMax = pointsMax;
    }

    public Double getAttendancePercentage() {
        return attendancePercentage;
    }

    public void setAttendancePercentage(Double attendancePercentage) {
        this.attendancePercentage = attendancePercentage;
    }
}

