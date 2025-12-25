package studentmanagementsystem;

public class StudentFactory {
    public static Student createStudent(String name, String type, String phone) {
         switch (type) {
    case "Undergraduate":
        return new UnderGraduateStudent(name, phone);
    case "Graduate":
        return new GraduateStudent(name, phone);
    case "PartTime":
        return new PartTimeStudent(name, phone);
    default:
        throw new IllegalArgumentException("Unknown student type: " + type);
}

    }
}
