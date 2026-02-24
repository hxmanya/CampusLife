public class AssignmentTask {
    private String title;
    private Course course;
    private int estimatedHours;
    private int daysUntilDue; // 0 today, 1 tomorrow, ...
    private boolean completed;

    public AssignmentTask(String title, Course course, int estimatedHours, int daysUntilDue) {
        this.title = title;
        this.course = course;
        this.estimatedHours = estimatedHours;
        this.daysUntilDue = daysUntilDue;
        this.completed = false;
    }

    public String getTitle() {
        return this.title;
    }

    public Course getCourse() {
        return this.course;
    }

    public int getEstimatedHours() {
        return this.estimatedHours;
    }

    public int getDaysUntilDue() {
        return this.daysUntilDue;
    }

    public boolean isCompleted() {
        return this.completed;
    }

    public void markCompleted() {
        this.completed = true;
    }

    public boolean isUrgent() {
        return this.daysUntilDue <= 2 && !this.completed;
    }

    @Override
    public String toString() {
        return "AssignmentTask{title='" + this.title
                + "', course='" + this.course.getName()
                + "', estHours=" + this.estimatedHours
                + ", dueIn=" + this.daysUntilDue
                + ", completed=" + this.completed + "}";
    }
}