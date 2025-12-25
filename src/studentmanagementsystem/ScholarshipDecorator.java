package studentmanagementsystem;

public class ScholarshipDecorator extends StudentDecorator {

    public ScholarshipDecorator(Student student) {
        super(student); // ✔ نمرر الـ object
    }
    @Override
    public String getStatus() 
    {
           return student.getStatus() + " Scholarship Student";
    }

}