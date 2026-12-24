// Mordecai Eshun | 22445469 | Question 4

public class LectureCourse extends Course {
    private final int weeks;
    private final double lectureHoursPerWeek;

    public LectureCourse(String courseCode, String title, int credits, int weeks, double lectureHoursPerWeek) {
        super(courseCode, title, credits);
        this.weeks = weeks;
        this.lectureHoursPerWeek = lectureHoursPerWeek;
    }

    @Override
    public double calculateWorkloadHours() {
        return weeks * lectureHoursPerWeek * 1.5;
    }
}
