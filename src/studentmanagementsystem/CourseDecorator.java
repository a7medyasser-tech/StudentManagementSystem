package studentmanagementsystem;

public abstract class CourseDecorator extends Course {
    protected Course course;

    public CourseDecorator(Course course) {
        super(course.getName(), course.getCredits(), course.getType());
        this.course = course;
    }

    @Override
    public int getId() { return course.getId(); }

    @Override
    public String getName() { return course.getName(); }

    @Override
    public int getCredits() { return course.getCredits(); }

    @Override
    public String getType() { return course.getType(); }


}
