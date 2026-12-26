package week_05;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

/**
 *
 * @author chithanhdaica
 */
public class frmFileHash extends javax.swing.JFrame {
    
    private File selectedFile;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frmFileHash.class.getName());

    public frmFileHash() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtHash = new javax.swing.JTextArea();
        btnChonFile = new javax.swing.JButton();
        btnHashFile = new javax.swing.JButton();
        btnLuuHash = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("File Hash");

        jLabel2.setText("Hash");

        txtHash.setColumns(20);
        txtHash.setRows(5);
        jScrollPane1.setViewportView(txtHash);

        btnChonFile.setText("Chon File");
        btnChonFile.addActionListener(this::btnChonFileActionPerformed);

        btnHashFile.setText("Hash File");
        btnHashFile.addActionListener(this::btnHashFileActionPerformed);

        btnLuuHash.setText("Luu Hash");
        btnLuuHash.addActionListener(this::btnLuuHashActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(164, 164, 164)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(jLabel2)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 288, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(btnChonFile)
                .addGap(54, 54, 54)
                .addComponent(btnHashFile)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
                .addComponent(btnLuuHash)
                .addGap(27, 27, 27))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel1)
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 51, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnChonFile)
                    .addComponent(btnHashFile)
                    .addComponent(btnLuuHash))
                .addGap(73, 73, 73))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnChonFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChonFileActionPerformed
        JFileChooser fileChooser = new JFileChooser();
        int res = fileChooser.showOpenDialog(this);
        if(res == JFileChooser.APPROVE_OPTION){
            selectedFile = fileChooser.getSelectedFile();
        }
    }//GEN-LAST:event_btnChonFileActionPerformed

    private void btnHashFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHashFileActionPerformed
        if(selectedFile == null){
            JOptionPane.showMessageDialog(this, "Hay chon file di ki chu!!", "ERROR AC QUY 666", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try{
            byte[] fileBytes = Files.readAllBytes(selectedFile.toPath());
            String hash = calculateHash(fileBytes, "SHA-256");
            txtHash.setText(hash);
        } catch (IOException | NoSuchAlgorithmException e){
            JOptionPane.showMessageDialog(this, "Loi tinh toan hash thua ki chu !!" + e.getMessage(), "LOII!!!", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnHashFileActionPerformed

    private void btnLuuHashActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLuuHashActionPerformed
       JFileChooser fileChooser = new JFileChooser();
       int option = fileChooser.showSaveDialog(this);
       if(option == JFileChooser.APPROVE_OPTION){
           File file = fileChooser.getSelectedFile();
           String content = txtHash.getText();
           if(!file.getName().toLowerCase().endsWith(".txt")){
               file = new File(file.getParentFile(), file.getName() + ".txt");
           }
           try(FileWriter writer = new FileWriter(file)){
               writer.write(content);
               JOptionPane.showMessageDialog(this, "Luu hash thanh cong !!");
           } catch (IOException e){
               JOptionPane.showMessageDialog(this, "Loi luu hash !!" + e.getMessage(), "Loi !!", JOptionPane.ERROR_MESSAGE);
           }
       }
    }//GEN-LAST:event_btnLuuHashActionPerformed

    private String calculateHash(byte[] input, String algorithm)
            throws NoSuchAlgorithmException{
        MessageDigest md = MessageDigest.getInstance(algorithm);
        byte[] hashBytes = md.digest(input);
        StringBuilder sb = new StringBuilder();
        for(byte b : hashBytes){
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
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

        java.awt.EventQueue.invokeLater(() -> new frmFileHash().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnChonFile;
    private javax.swing.JButton btnHashFile;
    private javax.swing.JButton btnLuuHash;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea txtHash;
    // End of variables declaration//GEN-END:variables
}
