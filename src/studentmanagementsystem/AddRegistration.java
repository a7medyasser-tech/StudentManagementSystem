
package studentmanagementsystem;

import java.sql.*;          
import javax.swing.JOptionPane;

public class AddRegistration extends javax.swing.JFrame {

   
    public AddRegistration() {
        initComponents();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        Grade_Field1 = new javax.swing.JTextField();
        Registration_ID_Field1 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        StudentID_Field = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        CourseID_Field2 = new javax.swing.JTextField();
        Add = new javax.swing.JButton();
        Close2 = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Grade");
        jLabel1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 220, 130, 20));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Registration_ID");
        jLabel4.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 90, 140, 20));

        Grade_Field1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Grade_Field1ActionPerformed(evt);
            }
        });
        getContentPane().add(Grade_Field1, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 230, 280, -1));

        Registration_ID_Field1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Registration_ID_Field1ActionPerformed(evt);
            }
        });
        getContentPane().add(Registration_ID_Field1, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 90, 280, -1));

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Student_ID");
        jLabel5.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 130, 130, 20));

        StudentID_Field.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                StudentID_FieldActionPerformed(evt);
            }
        });
        getContentPane().add(StudentID_Field, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 130, 280, -1));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Course_ID");
        jLabel2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 180, 130, 20));

        CourseID_Field2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CourseID_Field2ActionPerformed(evt);
            }
        });
        getContentPane().add(CourseID_Field2, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 180, 280, -1));

        Add.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        Add.setIcon(new javax.swing.ImageIcon(getClass().getResource("/studentmanagementsystem/Images/save-icon--1.png"))); // NOI18N
        Add.setText("Registration");
        Add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddActionPerformed(evt);
            }
        });
        getContentPane().add(Add, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 400, 190, 40));

        Close2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        Close2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/studentmanagementsystem/Images/Close.png"))); // NOI18N
        Close2.setText("Close");
        Close2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Close2ActionPerformed(evt);
            }
        });
        getContentPane().add(Close2, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 400, 190, 40));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/studentmanagementsystem/Images/add background.jpg"))); // NOI18N
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 778, 491));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Grade_Field1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Grade_Field1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Grade_Field1ActionPerformed

    private void Registration_ID_Field1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Registration_ID_Field1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Registration_ID_Field1ActionPerformed

    private void StudentID_FieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_StudentID_FieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_StudentID_FieldActionPerformed

    private void CourseID_Field2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CourseID_Field2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CourseID_Field2ActionPerformed

    private void AddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddActionPerformed
try {
    String regIdStr = Registration_ID_Field1.getText().trim();
    String studentIdStr = StudentID_Field.getText().trim();
    String courseIdStr = CourseID_Field2.getText().trim();
    String grade = Grade_Field1.getText().trim();

    // ----------- Validations -----------
    if (regIdStr.isEmpty() || studentIdStr.isEmpty() || courseIdStr.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter Registration ID, Student ID and Course ID!");
        return;
    }

    int regId = Integer.parseInt(regIdStr);
    int studentId = Integer.parseInt(studentIdStr);
    int courseId = Integer.parseInt(courseIdStr);

    IDatabase dbProxy = new DatabaseProxy(true);
    Connection conn = dbProxy.getConnection();

    String sql = "INSERT INTO Registrations (registration_id, student_id, course_id, grade) VALUES (?, ?, ?, ?)";
    PreparedStatement stmt = conn.prepareStatement(sql);

    stmt.setInt(1, regId);
    stmt.setInt(2, studentId);
    stmt.setInt(3, courseId);
    stmt.setString(4, grade);

    stmt.executeUpdate();

    JOptionPane.showMessageDialog(this, "Student registered successfully!");

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Registration ID already exists or student already registered!");
        System.out.print(e.getMessage());
    } 
      catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "IDs must be numbers!");
         System.out.print(e.getMessage());

      }

    }//GEN-LAST:event_AddActionPerformed

    private void Close2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Close2ActionPerformed
        int a=  JOptionPane.showConfirmDialog(null, "Do you really want to Logout ? ",
            "Select", JOptionPane.YES_NO_OPTION);
        if(a==0){
            setVisible(false);
            new RegistrationGUI().setVisible(true);
        }
    }//GEN-LAST:event_Close2ActionPerformed

   
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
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
            java.util.logging.Logger.getLogger(AddRegistration.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AddRegistration.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AddRegistration.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AddRegistration.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AddRegistration().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Add;
    private javax.swing.JButton Close2;
    private javax.swing.JTextField CourseID_Field2;
    private javax.swing.JTextField Grade_Field1;
    private javax.swing.JTextField Registration_ID_Field1;
    private javax.swing.JTextField StudentID_Field;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    // End of variables declaration//GEN-END:variables
}
