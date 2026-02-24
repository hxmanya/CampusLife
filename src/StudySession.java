public class StudySession {
    private Course course;
    private int minutes;

    public StudySession(Course course, int minutes) {
        this.course = course;
        this.minutes = minutes;
    }

    public Course getCourse() {
        return this.course;
    }

    public int getMinutes() {
        return this.minutes;
    }

    public double hours() {
        return this.minutes / 60.0;
    }

    @Override
    public String toString() {
        return "StudySession{course='" + this.course.getName() + "', minutes=" + this.minutes + "}";
    }
}