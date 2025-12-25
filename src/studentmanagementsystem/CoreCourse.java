package studentmanagementsystem;

public class CoreCourse extends Course {

    public CoreCourse(String name, int credits) {
        super(name, credits, "Core");
    }
     @Override
    public String getStatus() {
        return "Core";
    }

}
