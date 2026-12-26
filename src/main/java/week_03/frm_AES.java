package week_03;

import java.io.IOException;
import javax.swing.JOptionPane;

/**
 *
 * @author chithanhdaica
 */
public class frm_AES extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frm_AES.class.getName());
    private static final String REGISTRATION_FILE = "registration.key";
    private boolean isLoggedIn = false;

    public frm_AES() {
        initComponents();
        updateButtonState();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        jLabel4 = new javax.swing.JLabel();
        txtTicket = new javax.swing.JTextField();
        btnRegister = new javax.swing.JButton();
        btnLogin = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtPlaintext = new javax.swing.JTextArea();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtCiphertext = new javax.swing.JTextArea();
        btnEncrypt = new javax.swing.JButton();
        btnDecrypt = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("AES DEMO");

        jLabel2.setText("Username:");

        jLabel3.setText("Password:");

        jLabel4.setText("Ticket:");

        txtTicket.setEditable(false);

        btnRegister.setText("Dang Ky");
        btnRegister.addActionListener(this::btnRegisterActionPerformed);

        btnLogin.setText("Dang Nhap");
        btnLogin.addActionListener(this::btnLoginActionPerformed);

        jLabel5.setText("Plaintext:");

        txtPlaintext.setColumns(20);
        txtPlaintext.setLineWrap(true);
        txtPlaintext.setRows(5);
        jScrollPane1.setViewportView(txtPlaintext);

        jLabel6.setText("Ciphertext:");

        txtCiphertext.setColumns(20);
        txtCiphertext.setLineWrap(true);
        txtCiphertext.setRows(5);
        jScrollPane2.setViewportView(txtCiphertext);

        btnEncrypt.setText("Ma Hoa");
        btnEncrypt.addActionListener(this::btnEncryptActionPerformed);

        btnDecrypt.setText("Giai Ma");
        btnDecrypt.addActionListener(this::btnDecryptActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtUsername)
                            .addComponent(txtPassword)
                            .addComponent(txtTicket)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnRegister)
                                .addGap(20, 20, 20)
                                .addComponent(btnLogin))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 310, Short.MAX_VALUE)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 310, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnEncrypt)
                                .addGap(20, 20, 20)
                                .addComponent(btnDecrypt)))))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtTicket, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegister)
                    .addComponent(btnLogin))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEncrypt)
                    .addComponent(btnDecrypt))
                .addGap(15, 15, 15))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegisterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegisterActionPerformed
        String username = txtUsername.getText();
        String password = new String(txtPassword.getPassword());
        
        if(username.isEmpty() || password.isEmpty()){
            showError("Bo trong ten voi mat khau la hong duoc dau ki chu !!");
            return;
        }
        try{
            String registrationKey = AESCipher.generateRegistrationKey(username, password);
            AESCipher.saveRegistrationKeyToFile(registrationKey, REGISTRATION_FILE);
            JOptionPane.showMessageDialog(this, "Dang ky xong !! Gio dang nhap di ki chu");
        } catch (IOException e){
            showError("Luu dang ky hong duoc !! " + e.getMessage());
        }
    }//GEN-LAST:event_btnRegisterActionPerformed

    private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoginActionPerformed
        String username = txtUsername.getText();
        String password = new String(txtPassword.getPassword());
        
        if(username.isEmpty() || password.isEmpty()){
            showError("Bo trong ten voi mat khau la hong duoc dau ki chu !!");
            return;
        }
        try{
            String keyFromFile = AESCipher.readRegistrationKeyFromFile(REGISTRATION_FILE);
            String registrationKey = AESCipher.generateRegistrationKey(username, password);
            
            isLoggedIn = keyFromFile.equals(registrationKey);
            updateButtonState();
            if(isLoggedIn){
                txtTicket.setText(registrationKey);
                JOptionPane.showMessageDialog(this, "Moi ki chu vo nha !! Ticket ne: " + registrationKey);
            }
            else{
                txtTicket.setText("");
                showError("Sai ten hoac mat khau roi, ki chu la ai vay ??");
            }
        } catch (IOException | ClassNotFoundException e){
            showError("Ki chu dang ky chua do ?? " + e.getMessage());
        }
    }//GEN-LAST:event_btnLoginActionPerformed

    private void btnEncryptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEncryptActionPerformed
        try{
            String plaintext = txtPlaintext.getText();
            String secretKey = new String(txtPassword.getPassword());
            txtCiphertext.setText(AESCipher.encrypt(plaintext, secretKey));
        } catch (Exception e){
            showError("Ma hoa hong duoc roi !! " + e.getMessage());
        }
    }//GEN-LAST:event_btnEncryptActionPerformed

    private void btnDecryptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDecryptActionPerformed
        try{
            String ciphertext = txtCiphertext.getText();
            String secretKey = new String(txtPassword.getPassword());
            txtPlaintext.setText(AESCipher.decrypt(ciphertext, secretKey));
        } catch (Exception e){
            showError("Giai ma hong ra ki chu oi !! " + e.getMessage());
        }
    }//GEN-LAST:event_btnDecryptActionPerformed

    // Chi cho ma hoa, giai ma sau khi dang nhap
    private void updateButtonState(){
        btnEncrypt.setEnabled(isLoggedIn);
        btnDecrypt.setEnabled(isLoggedIn);
    }

    private void showError(String message){
        JOptionPane.showMessageDialog(this, message, "LOII!!!", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> new frm_AES().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDecrypt;
    private javax.swing.JButton btnEncrypt;
    private javax.swing.JButton btnLogin;
    private javax.swing.JButton btnRegister;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea txtCiphertext;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextArea txtPlaintext;
    private javax.swing.JTextField txtTicket;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}
