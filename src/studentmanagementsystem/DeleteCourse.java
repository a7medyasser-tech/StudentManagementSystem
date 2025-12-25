package studentmanagementsystem;

import java.sql.*;          
import javax.swing.JOptionPane;

public class DeleteCourse extends javax.swing.JFrame {
    public DeleteCourse() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        CourseID_Field1 = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        CourseName_Field1 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        CourseCredits_Field = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        CourseType_ComboBox = new javax.swing.JComboBox<>();
        jComboBox1 = new javax.swing.JComboBox<>();
        Close3 = new javax.swing.JButton();
        Add = new javax.swing.JButton();
        Close2 = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        CourseID_Field1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CourseID_Field1ActionPerformed(evt);
            }
        });
        getContentPane().add(CourseID_Field1, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 90, 280, -1));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Course_ID");
        jLabel1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 90, 170, 20));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Course_Name");
        jLabel2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 130, 170, 20));

        CourseName_Field1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CourseName_Field1ActionPerformed(evt);
            }
        });
        getContentPane().add(CourseName_Field1, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 130, 280, -1));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Course_Credits");
        jLabel3.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 170, 170, 20));

        CourseCredits_Field.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CourseCredits_FieldActionPerformed(evt);
            }
        });
        getContentPane().add(CourseCredits_Field, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 170, 280, -1));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Course_Type");
        jLabel4.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 220, 170, 20));

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Course_HasScholarship");
        jLabel5.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 250, 180, 30));

        CourseType_ComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Chose", "Core", "ElectiveCourse", "Lab", " " }));
        getContentPane().add(CourseType_ComboBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 220, 280, -1));

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Chose", "Yes", "No", " " }));
        getContentPane().add(jComboBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 260, 280, -1));

        Close3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        Close3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/studentmanagementsystem/Images/search.png"))); // NOI18N
        Close3.setText("Search");
        Close3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Close3ActionPerformed(evt);
            }
        });
        getContentPane().add(Close3, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 90, 120, 30));

        Add.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        Add.setIcon(new javax.swing.ImageIcon(getClass().getResource("/studentmanagementsystem/Images/delete.png"))); // NOI18N
        Add.setText("Delete");
        Add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddActionPerformed(evt);
            }
        });
        getContentPane().add(Add, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 410, 120, 30));

        Close2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        Close2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/studentmanagementsystem/Images/Close.png"))); // NOI18N
        Close2.setText("Close");
        Close2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Close2ActionPerformed(evt);
            }
        });
        getContentPane().add(Close2, new org.netbeans.lib.awtextra.AbsoluteConstraints(602, 410, 110, 30));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/studentmanagementsystem/Images/add background.jpg"))); // NOI18N
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 778, 491));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void CourseID_Field1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CourseID_Field1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CourseID_Field1ActionPerformed

    private void CourseName_Field1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CourseName_Field1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CourseName_Field1ActionPerformed

    private void CourseCredits_FieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CourseCredits_FieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CourseCredits_FieldActionPerformed

    private void Close3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Close3ActionPerformed
        try {
            // ----------- قراءة Course ID فقط -----------
            String id = CourseID_Field1.getText().trim();

            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Course ID!");
                return;
            }

            int courseId = Integer.parseInt(id);

            // ----------- الحصول على Connection عبر Proxy + Singleton -----------
            IDatabase dbProxy = new DatabaseProxy(true); // Admin
            Connection conn = dbProxy.getConnection();

            if (conn != null) {

                // ----------- SQL SELECT -----------
                String sql = "SELECT course_name, credits, Courses_type FROM Courses WHERE course_id = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setInt(1, courseId);

                ResultSet rs = stmt.executeQuery();

                if (rs.next()) {
                    // ----------- ملء الفورم -----------
                    CourseName_Field1.setText(rs.getString("course_name"));
                    CourseCredits_Field.setText(String.valueOf(rs.getInt("credits")));

                    String type = rs.getString("Courses_type");
                    CourseType_ComboBox.setSelectedItem(type);

                    JOptionPane.showMessageDialog(this, "Course found ✔");
                } else {
                    JOptionPane.showMessageDialog(this, "Course ID not found!");
                }

            } else {
                JOptionPane.showMessageDialog(this, "Access denied! Cannot connect to database.");
            }

        }
        catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this, "Course ID must be a number!");
        }
        catch (SQLException sqle) {
            JOptionPane.showMessageDialog(this, "Database error: " + sqle.getMessage());
        }
        catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_Close3ActionPerformed

    private void AddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddActionPerformed
        try {
        // ----------- قراءة Course ID فقط -----------
        String id = CourseID_Field1.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Course ID!");
            return;
        }

        int courseId = Integer.parseInt(id);

        // ----------- تأكيد الحذف -----------
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this course?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
            }

        // ----------- الحصول على Connection عبر Proxy + Singleton -----------
        IDatabase dbProxy = new DatabaseProxy(true); // Admin
        Connection conn = dbProxy.getConnection();

        if (conn != null) {

        // ----------- SQL DELETE -----------
        String sql = "DELETE FROM Courses WHERE course_id = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, courseId);

        // ----------- تنفيذ الاستعلام -----------
        int rowsDeleted = stmt.executeUpdate();

        if (rowsDeleted > 0) {
            dbProxy.executeQuery("Course deleted: ID = " + courseId);
            JOptionPane.showMessageDialog(this, "Course deleted successfully!");

            // ----------- مسح الفورم بعد الحذف -----------
            CourseID_Field1.setText("");
            CourseName_Field1.setText("");
            CourseCredits_Field.setText("");
            CourseType_ComboBox.setSelectedIndex(0);

        } else {
            JOptionPane.showMessageDialog(this, "Course ID not found!");
        }

        } else {
            JOptionPane.showMessageDialog(this, "Access denied! Cannot connect to database.");
        }

        }
        catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this, "Course ID must be a number!");
        }
        catch (SQLException sqle) {
            JOptionPane.showMessageDialog(this, "Database error: " + sqle.getMessage());
        }
        catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }


    }//GEN-LAST:event_AddActionPerformed

    private void Close2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Close2ActionPerformed
        int a=  JOptionPane.showConfirmDialog(null, "Do you really want to Logout ? ",
            "Select", JOptionPane.YES_NO_OPTION);
        if(a==0){
            setVisible(false);
            new CoursesGUI().setVisible(true);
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
            java.util.logging.Logger.getLogger(DeleteCourse.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(DeleteCourse.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(DeleteCourse.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(DeleteCourse.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new DeleteCourse().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Add;
    private javax.swing.JButton Close2;
    private javax.swing.JButton Close3;
    private javax.swing.JTextField CourseCredits_Field;
    private javax.swing.JTextField CourseID_Field1;
    private javax.swing.JTextField CourseName_Field1;
    private javax.swing.JComboBox<String> CourseType_ComboBox;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    // End of variables declaration//GEN-END:variables
}
