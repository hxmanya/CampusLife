public class ClubEvent extends PlanItem {
    private String clubName;

    public ClubEvent(String title, Course course, int estimatedHours, int daysUntilDue, String clubName) {
        super(title, course, estimatedHours, daysUntilDue);
        this.clubName = clubName;
    }

    public String getClubName() {
        return this.clubName;
    }

    @Override
    public boolean isUrgent() {
        return getDaysUntilDue() <= 1 && !isCompleted();
    }

    @Override
    public String getCategory() {
        return "Club Event";
    }

    @Override
    public String toString() {
        return "ClubEvent{title='" + getTitle()
                + "', club='" + this.clubName
                + "', course='" + getCourse().getName()
                + "', estHours=" + getEstimatedHours()
                + ", dueIn=" + getDaysUntilDue()
                + ", completed=" + isCompleted() + "}";
    }
}