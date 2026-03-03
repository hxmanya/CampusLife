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

        ArrayList<PlanItem> items = new ArrayList<>();
        items.add(new AssignmentTask("Lab 2", oop, 3, 1));
        items.add(new AssignmentTask("Project CampusLife 2.0", oop, 6, 4));
        items.add(new AssignmentTask("Homework Set A", discrete, 4, 2));
        items.add(new ExamPreparation("Quiz Prep", discrete, 2, 0, "Quiz"));
        items.add(new AssignmentTask("Essay Draft", english, 3, 5));
        items.add(new ClubEvent("English Speaking Club", english, 2, 1, "Speaking Club"));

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

        System.out.println("\n=== Plan Items ===");
        for (PlanItem item : items) {
            if (item.isUrgent()) {
                System.out.println(item + "  <-- URGENT");
            } else {
                System.out.println(item);
            }
        }

        int remainingHours = 0;
        for (PlanItem item : items) {
            if (!item.isCompleted()) {
                remainingHours += item.getEstimatedHours();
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

        PlanItem mostUrgent = null;
        for (PlanItem item : items) {
            if (!item.isCompleted()) {
                if (mostUrgent == null || item.getDaysUntilDue() < mostUrgent.getDaysUntilDue()) {
                    mostUrgent = item;
                }
            }
        }

        if (mostUrgent != null) {
            System.out.println("\nMost urgent activity: " + mostUrgent.getTitle());
        }

        System.out.println("\n=== Mark one item completed ===");
        PlanItem updated = items.get(2); // Homework Set A
        updated.markCompleted();

        System.out.println("Updated item: " + updated);

        int newRemainingHours = 0;
        for (PlanItem item : items) {
            if (!item.isCompleted()) {
                newRemainingHours += item.getEstimatedHours();
            }
        }
        System.out.println("New remaining estimated hours: " + newRemainingHours);
    }
}