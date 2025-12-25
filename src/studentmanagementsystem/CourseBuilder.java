package studentmanagementsystem;

public class CourseBuilder {
    private int id;
    private String name;
    private int credits;
    private String type;
    private boolean hasScholarship;


    public CourseBuilder setId(int id) {
        this.id = id;
        return this;
    }

    public CourseBuilder setName(String name) {
        this.name = name;
        return this;
    }

    public CourseBuilder setCredits(int credits) {
        this.credits = credits;
        return this;
    }

    public CourseBuilder setType(String type) {
        this.type = type;
        return this;
    }
    
 public CourseBuilder setHasScholarship(boolean hasScholarship) {
        this.hasScholarship = hasScholarship;
        return this;
    }
    public Course build() {
        Course course = CourseFactory.createCourse(name, type, credits);
         if (hasScholarship) {
            course = new DiscountDecorator(course);
        }
        course.setId(id);
        return course;
    }
}
