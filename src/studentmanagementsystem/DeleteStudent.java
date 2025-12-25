package studentmanagementsystem;
import java.sql.*;
import javax.swing.JOptionPane;
import javax.swing.JOptionPane;


public class DeleteStudent extends javax.swing.JFrame {

    
    public DeleteStudent() {
        initComponents();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel5 = new javax.swing.JLabel();
        StudentID_Field1 = new javax.swing.JTextField();
        Close3 = new javax.swing.JButton();
        StudentName_Field1 = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        StudentPhone_Field = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jComboBox2 = new javax.swing.JComboBox<>();
        Student_HasScholarshipComboBox = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        Add = new javax.swing.JButton();
        Close2 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(778, 491));
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Student_ID");
        jLabel5.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 107, 110, 20));

        StudentID_Field1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                StudentID_Field1ActionPerformed(evt);
            }
        });
        getContentPane().add(StudentID_Field1, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 110, 280, -1));

        Close3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        Close3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/studentmanagementsystem/Images/search.png"))); // NOI18N
        Close3.setText("Search");
        Close3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Close3ActionPerformed(evt);
            }
        });
        getContentPane().add(Close3, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 110, 120, 30));

        StudentName_Field1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                StudentName_Field1ActionPerformed(evt);
            }
        });
        getContentPane().add(StudentName_Field1, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 160, 280, -1));

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("Student_Name");
        jLabel7.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 157, 110, 20));

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("Student_Phone");
        jLabel8.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 200, 110, 30));
        getContentPane().add(StudentPhone_Field, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 210, 280, -1));

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel9.setText("Student_Type");
        jLabel9.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 250, 110, 30));

        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Chose", "Undergraduate", "Graduate", "Part-time", " " }));
        jComboBox2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox2ActionPerformed(evt);
            }
        });
        getContentPane().add(jComboBox2, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 250, 280, -1));

        Student_HasScholarshipComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Chose", "Yes", "No", " " }));
        Student_HasScholarshipComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Student_HasScholarshipComboBoxActionPerformed(evt);
            }
        });
        getContentPane().add(Student_HasScholarshipComboBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 300, 280, -1));

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.setText("Student_HasScholarship");
        jLabel10.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 300, 200, 30));

        Add.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        Add.setIcon(new javax.swing.ImageIcon(getClass().getResource("/studentmanagementsystem/Images/delete.png"))); // NOI18N
        Add.setText("Delete");
        Add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddActionPerformed(evt);
            }
        });
        getContentPane().add(Add, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 410, 150, 30));

        Close2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        Close2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/studentmanagementsystem/Images/Close.png"))); // NOI18N
        Close2.setText("Close");
        Close2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Close2ActionPerformed(evt);
            }
        });
        getContentPane().add(Close2, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 410, 120, 30));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/studentmanagementsystem/Images/add background.jpg"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 778, 491));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void StudentID_Field1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_StudentID_Field1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_StudentID_Field1ActionPerformed

    private void Close3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Close3ActionPerformed
        try {
            // ----------- قراءة الـ ID -----------
            String id = StudentID_Field1.getText().trim();

            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter student ID!");
                return;
            }

            // ----------- الحصول على Connection (Proxy + Singleton) -----------
            IDatabase dbProxy = new DatabaseProxy(true); // Admin
            Connection conn = dbProxy.getConnection();

            if (conn == null) {
                JOptionPane.showMessageDialog(this, "Access denied! Cannot connect to database.");
                return;
            }

            // ----------- SQL Search -----------
            String sql = "SELECT * FROM Students WHERE student_id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, Integer.parseInt(id));

            ResultSet rs = stmt.executeQuery();

            // ----------- لو الطالب موجود -----------
            if (rs.next()) {
                StudentName_Field1.setText(rs.getString("name"));
                StudentPhone_Field.setText(rs.getString("phone"));
                jComboBox2.setSelectedItem(rs.getString("student_type"));

                boolean hasScholarship = rs.getBoolean("hasScholarship");
                Student_HasScholarshipComboBox.setSelectedItem(
                    hasScholarship ? "Yes" : "No"
                );

                JOptionPane.showMessageDialog(this, "Student found!");

                // فتح الحقول للتعديل
                StudentName_Field1.setEnabled(true);
                StudentPhone_Field.setEnabled(true);
                jComboBox2.setEnabled(true);
                Student_HasScholarshipComboBox.setEnabled(true);

            } else {
                JOptionPane.showMessageDialog(this, "Student not found!");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "ID must be a number!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }//GEN-LAST:event_Close3ActionPerformed

    private void StudentName_Field1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_StudentName_Field1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_StudentName_Field1ActionPerformed

    private void jComboBox2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox2ActionPerformed

    private void Student_HasScholarshipComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Student_HasScholarshipComboBoxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Student_HasScholarshipComboBoxActionPerformed

    private void AddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddActionPerformed
try {
    // ----------- قراءة ID فقط -----------
    String id = StudentID_Field1.getText().trim();

    // ----------- Validation -----------
    if (id.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter ID to delete!");
        return;
    }

    int studentId = Integer.parseInt(id);

    // ----------- تأكيد الحذف -----------
    int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this student?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
    );

    if (confirm != JOptionPane.YES_OPTION) {
        return;
    }

    // ----------- DB via Proxy + Singleton -----------
    IDatabase dbProxy = new DatabaseProxy(true); // Admin
    Connection conn = dbProxy.getConnection();

    if (conn != null) {

        // ----------- Delete SQL -----------
        String sql = "DELETE FROM Students WHERE student_id=?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, studentId);

        int rowsDeleted = stmt.executeUpdate();

        if (rowsDeleted > 0) {
            JOptionPane.showMessageDialog(this, "Student deleted successfully!");
            dbProxy.executeQuery("Student deleted: " + studentId);

            // ----------- مسح الفورم بعد الحذف -----------
            StudentID_Field1.setText("");
            StudentName_Field1.setText("");
            StudentPhone_Field.setText("");
            jComboBox2.setSelectedIndex(0);
            Student_HasScholarshipComboBox.setSelectedIndex(0);

        } else {
            JOptionPane.showMessageDialog(this, "Student ID not found!");
        }

    } else {
        JOptionPane.showMessageDialog(this, "Access denied! Cannot connect to database.");
    }

} catch (NumberFormatException e) {
    JOptionPane.showMessageDialog(this, "ID must be a number!");
} catch (SQLException e) {
    JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
} catch (Exception e) {
    JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
}

        
    }//GEN-LAST:event_AddActionPerformed

    private void Close2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Close2ActionPerformed
        int a=  JOptionPane.showConfirmDialog(null, "Do you really want to Logout ? ",
            "Select", JOptionPane.YES_NO_OPTION);
        if(a==0){
            setVisible(false);
            new StudentsGUI().setVisible(true);
        }
    }//GEN-LAST:event_Close2ActionPerformed

    /**
     * @param args the command line arguments
     */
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
            java.util.logging.Logger.getLogger(DeleteStudent.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(DeleteStudent.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(DeleteStudent.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(DeleteStudent.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new DeleteStudent().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Add;
    private javax.swing.JButton Close2;
    private javax.swing.JButton Close3;
    private javax.swing.JTextField StudentID_Field1;
    private javax.swing.JTextField StudentName_Field1;
    private javax.swing.JTextField StudentPhone_Field;
    private javax.swing.JComboBox<String> Student_HasScholarshipComboBox;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    // End of variables declaration//GEN-END:variables
}
