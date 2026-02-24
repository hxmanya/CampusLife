import java.util.ArrayList;

public class CampusLifeApp {
    public static void main(String[] args) {
        Course oop = new Course("OOP", "Ms. Ajar", 6);
        Course discrete = new Course("Discrete Math", "Mr. Sherali", 5);
        Course english = new Course("English", "Mr. Murray", 3);

        ArrayList<Course> courses = new ArrayList<>();
        courses.add(oop);
        courses.add(discrete);
        courses.add(english);

        ArrayList<AssignmentTask> tasks = new ArrayList<>();
        tasks.add(new AssignmentTask("Lab 2", oop, 3, 1));
        tasks.add(new AssignmentTask("Project CampusLife", oop, 6, 4));
        tasks.add(new AssignmentTask("Homework Set A", discrete, 4, 2));
        tasks.add(new AssignmentTask("Quiz Prep", discrete, 2, 0));
        tasks.add(new AssignmentTask("Essay Draft", english, 3, 5));

        ArrayList<StudySession> sessions = new ArrayList<>();
        sessions.add(new StudySession(oop, 90));
        sessions.add(new StudySession(oop, 60));
        sessions.add(new StudySession(discrete, 120));
        sessions.add(new StudySession(english, 45));
        sessions.add(new StudySession(english, 60));

        System.out.println("=== Courses ===");
        for (Course c : courses) {
            System.out.println(c);
        }

        System.out.println("\n=== Assignments ===");
        for (AssignmentTask t : tasks) {
            if (t.isUrgent()) {
                System.out.println(t + "  <-- URGENT");
            } else {
                System.out.println(t);
            }
        }

        int remainingHours = 0;
        for (AssignmentTask t : tasks) {
            if (!t.isCompleted()) {
                remainingHours += t.getEstimatedHours();
            }
        }
        System.out.println("\nRemaining estimated hours (incomplete): " + remainingHours);

        System.out.println("\n=== Study time per course (hours) ===");
        for (Course c : courses) {
            double sum = 0.0;
            for (StudySession s : sessions) {
                if (s.getCourse() == c) {
                    sum += s.hours();
                }
            }
            System.out.println(c.getName() + ": " + sum);
        }

        System.out.println("\n=== Mark one assignment completed ===");
        AssignmentTask updated = tasks.get(2); // Homework Set A
        updated.markCompleted();

        System.out.println("Updated assignment: " + updated);

        int newRemainingHours = 0;
        for (AssignmentTask t : tasks) {
            if (!t.isCompleted()) {
                newRemainingHours += t.getEstimatedHours();
            }
        }
        System.out.println("New remaining estimated hours: " + newRemainingHours);
    }
}