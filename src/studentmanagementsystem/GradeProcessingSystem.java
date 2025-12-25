package studentmanagementsystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class GradeProcessingSystem {
    private static GradeProcessingSystem instance;

    private GradeProcessingSystem() { }

    public static GradeProcessingSystem getInstance() {
        if (instance == null) {
            instance = new GradeProcessingSystem();
        }
        return instance;
    }

    // isAdmin لتحديد صلاحيات المستخدم
    public void assignGrade(int studentId, int courseId, double grade, boolean isAdmin) {
        try {
            // استخدام Proxy بدلاً من الاتصال المباشر
            IDatabase dbProxy = new DatabaseProxy(isAdmin);
            Connection conn = dbProxy.getConnection();

            if (conn != null) {
                String sql = "UPDATE Registrations SET grade=? WHERE student_id=? AND course_id=?";
                PreparedStatement pstmt = conn.prepareStatement(sql);
                pstmt.setDouble(1, grade);
                pstmt.setInt(2, studentId);
                pstmt.setInt(3, courseId);
                pstmt.executeUpdate();

                // Logging عبر Proxy
                dbProxy.executeQuery("Grade assigned: Student " + studentId + ", Course " + courseId + ", Grade " + grade);

                System.out.println("Grade assigned successfully!");
            } else {
                System.out.println("Access denied! Cannot assign grade.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
