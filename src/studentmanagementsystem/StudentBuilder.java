package studentmanagementsystem;

public class StudentBuilder {
    private int id;
    private String name;
    private String type;
    private String phone;
    private boolean hasScholarship;

    public StudentBuilder setId(int id) {
        this.id = id;
        return this;
    }
    public StudentBuilder setName(String name) {
        this.name = name;
        return this;
    }
    public StudentBuilder setType(String type) {
        this.type = type;
        return this;
    }
    public StudentBuilder setPhone(String phone) {
        this.phone = phone;
        return this;
    }
    public StudentBuilder setHasScholarship(boolean hasScholarship) {
        this.hasScholarship = hasScholarship;
        return this;
    }
    public Student build() {
        Student student = StudentFactory.createStudent(name, type, phone);

        if (hasScholarship) {
            student = new ScholarshipDecorator(student);
        }
        student.setId(id);  // ضبط الـ ID هنا
        return student;
    }
}
