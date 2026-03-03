public class AssignmentTask extends PlanItem {
    public AssignmentTask(String title, Course course, int estimatedHours, int daysUntilDue) {
        super(title, course, estimatedHours, daysUntilDue);
    }

    @Override
    public boolean isUrgent() {
        return getDaysUntilDue() <= 2 && !isCompleted();
    }

    @Override
    public String getCategory() {
        return "Assignment";
    }

    @Override
    public String toString() {
        return "AssignmentTask{title='" + getTitle()
                + "', course='" + getCourse().getName()
                + "', estHours=" + getEstimatedHours()
                + ", dueIn=" + getDaysUntilDue()
                + ", completed=" + isCompleted() + "}";
    }
}