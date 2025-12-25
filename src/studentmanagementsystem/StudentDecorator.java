package studentmanagementsystem;

public abstract class StudentDecorator extends Student {
    protected Student student;
    public StudentDecorator(Student student) {
        super(student.getName(), student.getType(), student.getPhone());
        this.student = student;
    }
    @Override
    public int getId() {
        return student.getId();
    }
    @Override
    public String getName() {
        return student.getName();
    }
    @Override
    public String getType() {
        return student.getType();
    }
    @Override
    public String getPhone() {
        return student.getPhone();
    }
}
