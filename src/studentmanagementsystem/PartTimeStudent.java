package studentmanagementsystem;


public class PartTimeStudent extends Student {
    
    public PartTimeStudent(String name ,String phone ) {
        super(name, "PartTimeStudent",phone);
    }
    @Override
    public String getStatus() {
          return "PartTimeStudent";
}
    
}
