package studentmanagementsystem;

public abstract class Course {
    private int id;
    private int credits;
    private String name;
    private String type;

    public Course(String name, int credits, String type) {
        this.name = name;
        this.credits = credits;
        this.type = type;
    }

        public abstract String getStatus();

    public int getId() { return id; }
    public int getCredits() { return credits; }
    public String getName() { return name; }
    public String getType() { return type; }

    public void setId(int id) {
        this.id = id;
    }
}
