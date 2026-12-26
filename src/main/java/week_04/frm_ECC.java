package week_04;

import java.io.IOException;
import java.nio.file.Files;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Base64;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

/**
 *
 * @author chithanhdaica
 */
public class frm_ECC extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frm_ECC.class.getName());
    private PublicKey publicKey;
    private PrivateKey privateKey;

    public frm_ECC() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtPlaintext = new javax.swing.JTextArea();
        jLabel3 = new javax.swing.JLabel();
        txtPublicKey = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtPrivateKey = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtCiphertext = new javax.swing.JTextArea();
        btnGenerateKeys = new javax.swing.JButton();
        btnLoadKeys = new javax.swing.JButton();
        btnEncrypt = new javax.swing.JButton();
        btnDecrypt = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("ECC DEMO");

        jLabel2.setText("Plaintext:");

        txtPlaintext.setColumns(20);
        txtPlaintext.setLineWrap(true);
        txtPlaintext.setRows(5);
        jScrollPane1.setViewportView(txtPlaintext);

        jLabel3.setText("Public Key:");

        txtPublicKey.setEditable(false);

        jLabel4.setText("Private Key:");

        txtPrivateKey.setEditable(false);

        jLabel5.setText("Ciphertext:");

        txtCiphertext.setColumns(20);
        txtCiphertext.setLineWrap(true);
        txtCiphertext.setRows(5);
        jScrollPane2.setViewportView(txtCiphertext);

        btnGenerateKeys.setText("Tao Khoa");
        btnGenerateKeys.addActionListener(this::btnGenerateKeysActionPerformed);

        btnLoadKeys.setText("Nap Khoa");
        btnLoadKeys.addActionListener(this::btnLoadKeysActionPerformed);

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
                            .addComponent(jLabel5))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 310, Short.MAX_VALUE)
                            .addComponent(txtPublicKey)
                            .addComponent(txtPrivateKey)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 310, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnGenerateKeys)
                                .addGap(20, 20, 20)
                                .addComponent(btnLoadKeys)
                                .addGap(20, 20, 20)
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
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtPublicKey, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtPrivateKey, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGenerateKeys)
                    .addComponent(btnLoadKeys)
                    .addComponent(btnEncrypt)
                    .addComponent(btnDecrypt))
                .addGap(15, 15, 15))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGenerateKeysActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerateKeysActionPerformed
        try{
            KeyPair keyPair = ECCCipher.generateKeyPair();
            publicKey = keyPair.getPublic();
            privateKey = keyPair.getPrivate();
            showKeys();
            saveKey("Luu khoa cong khai", publicKey.getEncoded());
            saveKey("Luu khoa bi mat (dung cho ai xem nha)", privateKey.getEncoded());
        } catch (Exception e){
            showError("Tao khoa that bai !! " + e.getMessage());
        }
    }//GEN-LAST:event_btnGenerateKeysActionPerformed

    private void btnLoadKeysActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoadKeysActionPerformed
        try{
            byte[] publicBytes = loadKey("Chon file khoa cong khai");
            if(publicBytes != null) publicKey = ECCCipher.loadPublicKey(publicBytes);
            
            byte[] privateBytes = loadKey("Chon file khoa bi mat");
            if(privateBytes != null) privateKey = ECCCipher.loadPrivateKey(privateBytes);
            showKeys();
        } catch (Exception e){
            showError("Nap khoa that bai !! " + e.getMessage());
        }
    }//GEN-LAST:event_btnLoadKeysActionPerformed

    private void btnEncryptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEncryptActionPerformed
        if(publicKey == null){
            showError("Chua co khoa ma doi lam gi, tao khoa truoc nhen ki chu !!");
            return;
        }
        try{
            byte[] ciphertext = ECCCipher.encrypt(txtPlaintext.getText(), publicKey);
            txtCiphertext.setText(Base64.getEncoder().encodeToString(ciphertext));
        } catch (Exception e){
            showError("Ma hoa hong duoc roi !! " + e.getMessage());
        }
    }//GEN-LAST:event_btnEncryptActionPerformed

    private void btnDecryptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDecryptActionPerformed
        if(privateKey == null){
            showError("Chua co khoa ma doi lam gi, tao khoa truoc nhen ki chu !!");
            return;
        }
        try{
            byte[] ciphertext = Base64.getDecoder().decode(txtCiphertext.getText());
            txtPlaintext.setText(ECCCipher.decrypt(ciphertext, privateKey));
        } catch (Exception e){
            showError("Giai ma hong ra ki chu oi !! " + e.getMessage());
        }
    }//GEN-LAST:event_btnDecryptActionPerformed

    // Hien khoa len form duoi dang Base64
    private void showKeys(){
        if(publicKey != null){
            txtPublicKey.setText(Base64.getEncoder().encodeToString(publicKey.getEncoded()));
        }
        if(privateKey != null){
            txtPrivateKey.setText(Base64.getEncoder().encodeToString(privateKey.getEncoded()));
        }
    }

    private void saveKey(String title, byte[] key) throws IOException {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle(title);
        if(fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION){
            Files.writeString(fileChooser.getSelectedFile().toPath(), Base64.getEncoder().encodeToString(key));
            JOptionPane.showMessageDialog(this, "Cat khoa ky roi nhen !!");
        }
    }

    // Tra ve null neu nguoi dung bam Cancel
    private byte[] loadKey(String title) throws IOException {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle(title);
        if(fileChooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION){
            return null;
        }
        String key = Files.readString(fileChooser.getSelectedFile().toPath());
        return Base64.getDecoder().decode(key.trim());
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

        java.awt.EventQueue.invokeLater(() -> new frm_ECC().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDecrypt;
    private javax.swing.JButton btnEncrypt;
    private javax.swing.JButton btnGenerateKeys;
    private javax.swing.JButton btnLoadKeys;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea txtCiphertext;
    private javax.swing.JTextArea txtPlaintext;
    private javax.swing.JTextField txtPrivateKey;
    private javax.swing.JTextField txtPublicKey;
    // End of variables declaration//GEN-END:variables
}
