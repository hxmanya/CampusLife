public class Course {
    private String name;
    private String instructor;
    private int credits;

    public Course(String name, String instructor, int credits) {
        this.name = name;
        this.instructor = instructor;
        this.credits = credits;
    }

    public String getName() {
        return this.name;
    }

    public String getInstructor() {
        return this.instructor;
    }

    public int getCredits() {
        return this.credits;
    }

    @Override
    public String toString() {
        return "Course{name='" + this.name + "', instructor='" + this.instructor + "', credits=" + this.credits + "}";
    }
}