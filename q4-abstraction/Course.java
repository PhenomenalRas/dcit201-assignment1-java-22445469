// Mordecai Eshun | 22445469 | Question 4

public abstract class Course {
    private final String courseCode;
    private final String title;
    private final int credits;

    protected Course(String courseCode, String title, int credits) {
        this.courseCode = courseCode;
        this.title = title;
        this.credits = credits;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getTitle() {
        return title;
    }

    public int getCredits() {
        return credits;
    }

    public abstract double calculateWorkloadHours();

    public String getSyllabusSummary() {
        return courseCode + " - " + title + " (" + credits + " credits, "
            + calculateWorkloadHours() + " hrs)";
    }
}
