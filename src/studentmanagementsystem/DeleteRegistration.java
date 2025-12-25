package studentmanagementsystem;

import java.sql.*;          
import javax.swing.JOptionPane;

public class DeleteRegistration extends javax.swing.JFrame {

    public DeleteRegistration() {
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        Registration_ID_Field1 = new javax.swing.JTextField();
        StudentID_Field = new javax.swing.JTextField();
        CourseID_Field2 = new javax.swing.JTextField();
        Grade_Field1 = new javax.swing.JTextField();
        Close3 = new javax.swing.JButton();
        Close2 = new javax.swing.JButton();
        Add = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Grade");
        jLabel1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 220, 130, 20));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Course_ID");
        jLabel2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 180, 130, 20));

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Student_ID");
        jLabel5.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 130, 130, 20));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Registration_ID");
        jLabel4.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 90, 140, 20));

        Registration_ID_Field1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Registration_ID_Field1ActionPerformed(evt);
            }
        });
        getContentPane().add(Registration_ID_Field1, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 90, 280, -1));

        StudentID_Field.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                StudentID_FieldActionPerformed(evt);
            }
        });
        getContentPane().add(StudentID_Field, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 130, 280, -1));

        CourseID_Field2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CourseID_Field2ActionPerformed(evt);
            }
        });
        getContentPane().add(CourseID_Field2, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 180, 280, -1));

        Grade_Field1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Grade_Field1ActionPerformed(evt);
            }
        });
        getContentPane().add(Grade_Field1, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 230, 280, -1));

        Close3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        Close3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/studentmanagementsystem/Images/search.png"))); // NOI18N
        Close3.setText("Search");
        Close3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Close3ActionPerformed(evt);
            }
        });
        getContentPane().add(Close3, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 90, 150, 30));

        Close2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        Close2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/studentmanagementsystem/Images/Close.png"))); // NOI18N
        Close2.setText("Close");
        Close2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Close2ActionPerformed(evt);
            }
        });
        getContentPane().add(Close2, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 400, 140, 30));

        Add.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        Add.setIcon(new javax.swing.ImageIcon(getClass().getResource("/studentmanagementsystem/Images/delete.png"))); // NOI18N
        Add.setText("Delete");
        Add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddActionPerformed(evt);
            }
        });
        getContentPane().add(Add, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 410, 160, 30));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/studentmanagementsystem/Images/add background.jpg"))); // NOI18N
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 778, 491));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Registration_ID_Field1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Registration_ID_Field1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Registration_ID_Field1ActionPerformed

    private void StudentID_FieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_StudentID_FieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_StudentID_FieldActionPerformed

    private void CourseID_Field2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CourseID_Field2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CourseID_Field2ActionPerformed

    private void Grade_Field1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Grade_Field1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Grade_Field1ActionPerformed

    private void Close3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Close3ActionPerformed

        try {
            String studentIdStr = StudentID_Field.getText().trim();

            if (studentIdStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Student ID!");
                return;
            }

            int studentId = Integer.parseInt(studentIdStr);

            IDatabase dbProxy = new DatabaseProxy(true);
            Connection conn = dbProxy.getConnection();

            // ---- جلب التسجيل الأول للطالب ----
            String sql = "SELECT registration_id, course_id, grade FROM Registrations WHERE student_id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, studentId);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                // ملء الحقول بالبيانات
                Registration_ID_Field1.setText(String.valueOf(rs.getInt("registration_id")));
                CourseID_Field2.setText(String.valueOf(rs.getInt("course_id")));
                Grade_Field1.setText(rs.getString("grade"));

                JOptionPane.showMessageDialog(this, "Registration found!");
            } else {
                JOptionPane.showMessageDialog(this, "No registration found for this student!");
                // مسح الحقول لو مش موجود
                Registration_ID_Field1.setText("");
                CourseID_Field2.setText("");
                Grade_Field1.setText("");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Student ID must be a number!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }

    }//GEN-LAST:event_Close3ActionPerformed

    private void Close2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Close2ActionPerformed
        int a=  JOptionPane.showConfirmDialog(null, "Do you really want to Logout ? ",
            "Select", JOptionPane.YES_NO_OPTION);
        if(a==0){
            setVisible(false);
            new RegistrationGUI().setVisible(true);
        }
    }//GEN-LAST:event_Close2ActionPerformed

    private void AddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddActionPerformed
       try {
    String studentIdStr = StudentID_Field.getText().trim();

    if (studentIdStr.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter Student ID!");
        return;
    }

    int studentId = Integer.parseInt(studentIdStr);

    IDatabase dbProxy = new DatabaseProxy(true);
    Connection conn = dbProxy.getConnection();

    // ---- حذف كل تسجيلات الطالب بواسطة Student ID ----
    String sql = "DELETE FROM Registrations WHERE student_id = ?";
    PreparedStatement stmt = conn.prepareStatement(sql);
    stmt.setInt(1, studentId);

    int rowsDeleted = stmt.executeUpdate();

    if (rowsDeleted > 0) {
        JOptionPane.showMessageDialog(this, "All registrations for this student deleted successfully!");
        // مسح الحقول بعد الحذف
        StudentID_Field.setText("");
        CourseID_Field2.setText("");
        Grade_Field1.setText("");
        Registration_ID_Field1.setText("");
    } else {
        JOptionPane.showMessageDialog(this, "No registrations found for this Student ID.");
    }

} catch (NumberFormatException e) {
    JOptionPane.showMessageDialog(this, "Student ID must be a number!");
} catch (SQLException e) {
    JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
} catch (Exception e) {
    JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
}

    }//GEN-LAST:event_AddActionPerformed

   
    public static void main(String args[]) {
       
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(DeleteRegistration.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(DeleteRegistration.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(DeleteRegistration.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(DeleteRegistration.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new DeleteRegistration().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Add;
    private javax.swing.JButton Close2;
    private javax.swing.JButton Close3;
    private javax.swing.JTextField CourseID_Field2;
    private javax.swing.JTextField Grade_Field1;
    private javax.swing.JTextField Registration_ID_Field1;
    private javax.swing.JTextField StudentID_Field;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    // End of variables declaration//GEN-END:variables
}
