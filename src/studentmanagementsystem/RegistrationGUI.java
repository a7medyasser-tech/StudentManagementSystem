package studentmanagementsystem;

import javax.swing.JOptionPane;
public class RegistrationGUI extends javax.swing.JFrame {

    public RegistrationGUI() {
        initComponents();
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        AddStudentButton = new javax.swing.JButton();
        UpdateStudentButton = new javax.swing.JButton();
        DeleteStudentButton = new javax.swing.JButton();
        LogoutButton = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        AddStudentButton.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        AddStudentButton.setForeground(new java.awt.Color(0, 0, 0));
        AddStudentButton.setText("Registration");
        AddStudentButton.setBorder(javax.swing.BorderFactory.createEtchedBorder(new java.awt.Color(0, 0, 0), new java.awt.Color(51, 51, 51)));
        AddStudentButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddStudentButtonActionPerformed(evt);
            }
        });
        getContentPane().add(AddStudentButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(54, 60, 200, 60));

        UpdateStudentButton.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        UpdateStudentButton.setForeground(new java.awt.Color(0, 0, 0));
        UpdateStudentButton.setText("Update Grade");
        UpdateStudentButton.setBorder(javax.swing.BorderFactory.createEtchedBorder(new java.awt.Color(0, 0, 0), new java.awt.Color(51, 51, 51)));
        UpdateStudentButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UpdateStudentButtonActionPerformed(evt);
            }
        });
        getContentPane().add(UpdateStudentButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(284, 60, 200, 60));

        DeleteStudentButton.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        DeleteStudentButton.setForeground(new java.awt.Color(0, 0, 0));
        DeleteStudentButton.setText("Delete Registration");
        DeleteStudentButton.setBorder(javax.swing.BorderFactory.createEtchedBorder(new java.awt.Color(0, 0, 0), new java.awt.Color(51, 51, 51)));
        DeleteStudentButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DeleteStudentButtonActionPerformed(evt);
            }
        });
        getContentPane().add(DeleteStudentButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(524, 60, 200, 60));

        LogoutButton.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        LogoutButton.setForeground(new java.awt.Color(0, 0, 0));
        LogoutButton.setText("Logout");
        LogoutButton.setBorder(javax.swing.BorderFactory.createEtchedBorder(new java.awt.Color(0, 0, 0), new java.awt.Color(51, 51, 51)));
        LogoutButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LogoutButtonActionPerformed(evt);
            }
        });
        getContentPane().add(LogoutButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(294, 370, 200, 60));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/studentmanagementsystem/Images/Home Student.jpg"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 778, 491));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void AddStudentButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddStudentButtonActionPerformed
        setVisible(false);
        new AddRegistration().setVisible(true);
    }//GEN-LAST:event_AddStudentButtonActionPerformed

    private void UpdateStudentButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UpdateStudentButtonActionPerformed
        setVisible(false);
        new UpdateGrade().setVisible(true);
    }//GEN-LAST:event_UpdateStudentButtonActionPerformed

    private void DeleteStudentButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeleteStudentButtonActionPerformed
        setVisible(false);
        new DeleteRegistration().setVisible(true);
    }//GEN-LAST:event_DeleteStudentButtonActionPerformed

    private void LogoutButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LogoutButtonActionPerformed
        int a=  JOptionPane.showConfirmDialog(null, "Do you really want to Logout ? ",
            "Select", JOptionPane.YES_NO_OPTION);
        if(a==0){
            setVisible(false);
            new LoginFrame().setVisible(true);
    }//GEN-LAST:event_LogoutButtonActionPerformed
    }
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
            java.util.logging.Logger.getLogger(RegistrationGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(RegistrationGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(RegistrationGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(RegistrationGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new RegistrationGUI().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AddStudentButton;
    private javax.swing.JButton DeleteStudentButton;
    private javax.swing.JButton LogoutButton;
    private javax.swing.JButton UpdateStudentButton;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables

}
