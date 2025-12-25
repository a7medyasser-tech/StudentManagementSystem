package studentmanagementsystem;

public abstract class Student {
    private int id;
    private String name;
    private String type;
    private String phone;

    public Student(String name, String type, String phone) {
        this.name = name;
        this.type = type;
        this.phone = phone;
    }
    public abstract String getStatus();

    public int getId() { return id; }
    public String getPhone() { return phone; }
    public String getName() { return name; }
    public String getType() { return type; }

    public void setId(int id) {
        this.id = id;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
 