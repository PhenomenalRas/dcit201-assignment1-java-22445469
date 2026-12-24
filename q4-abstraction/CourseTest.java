// Mordecai Eshun | 22445469 | Question 4

public class CourseTest {
    public static void main(String[] args) {
        Course[] courses = {
            new LectureCourse("DCIT 201", "Object-Oriented Programming", 3, 13, 3.0),
            new LabCourse("DCIT 211", "Database Fundamentals Lab", 3, 13, 2.0)
        };

        for (Course course : courses) {
            System.out.println(course.getSyllabusSummary());
        }
    }
}
