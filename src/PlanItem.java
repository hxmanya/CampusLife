public class PlanItem {
    private String title;
    private Course course;
    private int estimatedHours;
    private int daysUntilDue;
    private boolean completed;

    public PlanItem(String title, Course course, int estimatedHours, int daysUntilDue) {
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

    public String getCategory() {
        return "General Plan Item";
    }

    @Override
    public String toString() {
        return "PlanItem{title='" + this.title
                + "', course='" + this.course.getName()
                + "', estHours=" + this.estimatedHours
                + ", daysUntilDue=" + this.daysUntilDue
                + ", completed=" + this.completed + "}";
    }
}