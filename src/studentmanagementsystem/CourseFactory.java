package studentmanagementsystem;

public class CourseFactory {
    public static Course createCourse(String name, String type , int Credits)
    {
       switch (type){
            case "Core":
                return new CoreCourse (name ,Credits);
            case "ElectiveCourse":
                return new ElectiveCourse  (name , Credits);
            case "Lab":
                return new LabCourse (name , Credits);
             default:
                throw new IllegalArgumentException("Unknown course type: " + type);
        }
    }
      
}
