
package studentmanagementsystem;

import java.awt.HeadlessException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class AddStudent extends javax.swing.JFrame {
    public AddStudent() {
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        StudentPhone_Field = new javax.swing.JTextField();
        StudentID_Field1 = new javax.swing.JTextField();
        StudentName_Field = new javax.swing.JTextField();
        Add = new javax.swing.JButton();
        Student_HasScholarshipComboBox = new javax.swing.JComboBox<>();
        jButton2 = new javax.swing.JButton();
        Close2 = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        jComboBox2 = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(778, 491));
        setMinimumSize(new java.awt.Dimension(778, 491));
        setPreferredSize(new java.awt.Dimension(778, 491));
        setResizable(false);
        setSize(new java.awt.Dimension(778, 491));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(869, 6, -1, -1));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Student_HasScholarship");
        jLabel1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 300, 200, 30));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Student_Phone");
        jLabel2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 200, 110, 30));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Student_Name");
        jLabel3.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 157, 110, 20));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Student_ID");
        jLabel4.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 107, 110, 20));
        getContentPane().add(StudentPhone_Field, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 200, 280, -1));

        StudentID_Field1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                StudentID_Field1ActionPerformed(evt);
            }
        });
        getContentPane().add(StudentID_Field1, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 100, 280, -1));

        StudentName_Field.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                StudentName_FieldActionPerformed(evt);
            }
        });
        getContentPane().add(StudentName_Field, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 150, 280, -1));

        Add.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        Add.setIcon(new javax.swing.ImageIcon(getClass().getResource("/studentmanagementsystem/Images/icons8-add-48.png"))); // NOI18N
        Add.setText("Add");
        Add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddActionPerformed(evt);
            }
        });
        getContentPane().add(Add, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 410, 100, 30));

        Student_HasScholarshipComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Chose", "Yes", "No", " " }));
        Student_HasScholarshipComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Student_HasScholarshipComboBoxActionPerformed(evt);
            }
        });
        getContentPane().add(Student_HasScholarshipComboBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 300, 280, -1));

        jButton2.setText("jButton1");
        getContentPane().add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(-320, 420, -1, -1));

        Close2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        Close2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/studentmanagementsystem/Images/Close.png"))); // NOI18N
        Close2.setText("Close");
        Close2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Close2ActionPerformed(evt);
            }
        });
        getContentPane().add(Close2, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 410, -1, 30));

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("Student_Type");
        jLabel6.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 250, 110, 30));

        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Chose", "Undergraduate", "Graduate", "PartTime", " " }));
        jComboBox2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox2ActionPerformed(evt);
            }
        });
        getContentPane().add(jComboBox2, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 250, 280, -1));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/studentmanagementsystem/Images/add background.jpg"))); // NOI18N
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 778, 491));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Student_HasScholarshipComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Student_HasScholarshipComboBoxActionPerformed
    }//GEN-LAST:event_Student_HasScholarshipComboBoxActionPerformed

    private void AddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddActionPerformed

  try {
    // ----------- قراءة البيانات من الفورم -----------
    String idStr = StudentID_Field1.getText().trim();
    String name = StudentName_Field.getText().trim();
    String type = jComboBox2.getSelectedItem().toString().trim();
    String phone = StudentPhone_Field.getText().trim();
    String scholarshipOption = Student_HasScholarshipComboBox.getSelectedItem().toString().trim();

    // ----------- Validations -----------
    if(idStr.isEmpty() || name.isEmpty() || phone.isEmpty() || type.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please fill all fields!");
        return;
    }

    boolean hasScholarship = scholarshipOption.equalsIgnoreCase("Yes");

    // ----------- إنشاء Student باستخدام Builder -----------
    Student student = new StudentBuilder()
                        .setId(Integer.parseInt(idStr))
                        .setName(name)
                        .setType(type)
                        .setPhone(phone)
                        .build();

    // ----------- تطبيق Decorator إذا فيه منحة -----------
    if(hasScholarship) {
        student = new ScholarshipDecorator(student);
    }

    // ----------- الاتصال بالـ DB -----------
    IDatabase dbProxy = new DatabaseProxy(true);
    Connection conn = dbProxy.getConnection();

    if(conn != null) {
        String sql = "INSERT INTO Students (student_id, name, student_type, phone, hasScholarship) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql);

        stmt.setInt(1, student.getId());
        stmt.setString(2, student.getName());
        stmt.setString(3, student.getType());
        stmt.setString(4, student.getPhone());
        stmt.setBoolean(5, hasScholarship);

        stmt.executeUpdate();
        dbProxy.executeQuery("Student added: " + student.getName());

        JOptionPane.showMessageDialog(this,
            "Student added successfully!\nStatus: "
            + (student.getStatus()));

        // ----------- إعادة تعيين الحقول -----------
        StudentID_Field1.setText("");
        StudentName_Field.setText("");
        StudentPhone_Field.setText("");
        jComboBox2.setSelectedIndex(0);
        Student_HasScholarshipComboBox.setSelectedIndex(0);

    } else {
        JOptionPane.showMessageDialog(this, "Access denied! Cannot connect to database.");
    }

} catch(NumberFormatException nfe) {
    JOptionPane.showMessageDialog(this, "ID must be a number!");
} catch(SQLException sqle) {
    JOptionPane.showMessageDialog(this, "Database error: " + sqle.getMessage());
} catch(Exception ex) {
    JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
}




    }//GEN-LAST:event_AddActionPerformed

    private void StudentID_Field1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_StudentID_Field1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_StudentID_Field1ActionPerformed

    private void Close2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Close2ActionPerformed
        int a=  JOptionPane.showConfirmDialog(null, "Do you really want to Logout ? ",
            "Select", JOptionPane.YES_NO_OPTION);
        if(a==0){
            setVisible(false);
            new StudentsGUI().setVisible(true);
        }
    }//GEN-LAST:event_Close2ActionPerformed

    private void StudentName_FieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_StudentName_FieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_StudentName_FieldActionPerformed

    private void jComboBox2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox2ActionPerformed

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
            java.util.logging.Logger.getLogger(AddStudent.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AddStudent.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AddStudent.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AddStudent.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AddStudent().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Add;
    private javax.swing.JButton Close2;
    private javax.swing.JTextField StudentID_Field1;
    private javax.swing.JTextField StudentName_Field;
    private javax.swing.JTextField StudentPhone_Field;
    private javax.swing.JComboBox<String> Student_HasScholarshipComboBox;
    private javax.swing.JButton jButton2;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
