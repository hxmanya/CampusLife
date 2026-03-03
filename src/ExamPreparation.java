public class ExamPreparation extends PlanItem {
    private String examType;

    public ExamPreparation(String title, Course course, int estimatedHours, int daysUntilDue, String examType) {
        super(title, course, estimatedHours, daysUntilDue);
        this.examType = examType;
    }

    public String getExamType() {
        return this.examType;
    }

    @Override
    public boolean isUrgent() {
        return getDaysUntilDue() <= 5 && !isCompleted();
    }

    @Override
    public String getCategory() {
        return "Exam Preparation";
    }

    @Override
    public String toString() {
        return "ExamPreparation{title='" + getTitle()
                + "', course='" + getCourse().getName()
                + "', examType='" + this.examType
                + "', estHours=" + getEstimatedHours()
                + ", dueIn=" + getDaysUntilDue()
                + ", completed=" + isCompleted() + "}";
    }
}