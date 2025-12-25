package studentmanagementsystem;

public class DiscountDecorator extends CourseDecorator {

    public DiscountDecorator(Course course) {
        super(course);
    }
    
  @Override
    public String getStatus() {
        return course.getStatus() + " (Discounted)";
    }

    
}
