package studentmanagementsystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CourseRegistrationSystem {
    private static CourseRegistrationSystem instance;

    private CourseRegistrationSystem() { }

    public static CourseRegistrationSystem getInstance() {
        if (instance == null) {
            instance = new CourseRegistrationSystem();
        }
        return instance;
    }

    public void registerStudent(int studentId, int courseId, boolean isAdmin) {
        try {
            // استخدام Proxy بدلاً من الاتصال المباشر
            IDatabase dbProxy = new DatabaseProxy(isAdmin);
            Connection conn = dbProxy.getConnection();

            if (conn != null) {
                String sql = "INSERT INTO Registrations(student_id, course_id) VALUES(?, ?)";
                PreparedStatement pstmt = conn.prepareStatement(sql);
                pstmt.setInt(1, studentId);
                pstmt.setInt(2, courseId);
                pstmt.executeUpdate();

                // Logging عبر Proxy
                dbProxy.executeQuery("Student " + studentId + " registered for Course " + courseId);

                System.out.println("Student registered successfully!");
            } else {
                System.out.println("Access denied! Cannot register student.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
