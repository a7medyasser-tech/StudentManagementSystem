
package studentmanagementsystem;

public class UnderGraduateStudent extends Student {
    
    public UnderGraduateStudent(String name , String phone) {
        super(name,"UnderGraduateStudent", phone );
    }

     @Override
    public String getStatus() {
            return "UnderGraduateStudent";
    }
    
}
