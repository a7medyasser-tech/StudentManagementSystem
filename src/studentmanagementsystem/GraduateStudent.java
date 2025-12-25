package studentmanagementsystem;

public class GraduateStudent extends Student{
    
    public GraduateStudent(String name ,String phone) {
        super(name, "GraduateStudent",phone);
    }
    @Override
    public String getStatus() {
            return "GraduateStudent";
    }
    
}
