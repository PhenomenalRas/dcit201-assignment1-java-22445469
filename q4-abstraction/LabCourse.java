// Mordecai Eshun | 22445469 | Question 4

public class LabCourse extends Course {
    private final int weeks;
    private final double labHoursPerWeek;

    public LabCourse(String courseCode, String title, int credits, int weeks, double labHoursPerWeek) {
        super(courseCode, title, credits);
        this.weeks = weeks;
        this.labHoursPerWeek = labHoursPerWeek;
    }

    @Override
    public double calculateWorkloadHours() {
        return weeks * labHoursPerWeek * 2.0;
    }
}
