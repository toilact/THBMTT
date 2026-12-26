package week_04;

import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/**
 *
 * @author chithanhdaica
 */
public class RSA_AES_Cipher {
    private static final int RSA_KEY_BYTES = 256; // RSA 2048 bit
    
    private PublicKey publicKey;
    private PrivateKey privateKey;
    
    public RSA_AES_Cipher() throws Exception {
        KeyPairGenerator keyGen = KeyPairGenerator.getInstance("RSA");
        keyGen.initialize(2048);
        KeyPair keyPair = keyGen.generateKeyPair();
        publicKey = keyPair.getPublic();
        privateKey = keyPair.getPrivate();
    }
    
    // Ket qua = khoa AES da ma hoa bang RSA (256 byte) + du lieu ma hoa bang AES
    public byte[] encrypt(String plaintext) throws Exception {
        KeyGenerator keyGen = KeyGenerator.getInstance("AES");
        keyGen.init(128);
        SecretKey secretKey = keyGen.generateKey();
        
        Cipher rsa = Cipher.getInstance("RSA");
        rsa.init(Cipher.ENCRYPT_MODE, publicKey);
        byte[] encryptedKey = rsa.doFinal(secretKey.getEncoded());
        
        Cipher aes = Cipher.getInstance("AES/ECB/PKCS5Padding");
        aes.init(Cipher.ENCRYPT_MODE, secretKey);
        byte[] encryptedData = aes.doFinal(plaintext.getBytes(StandardCharsets.UTF_8));
        
        byte[] combined = Arrays.copyOf(encryptedKey, encryptedKey.length + encryptedData.length);
        System.arraycopy(encryptedData, 0, combined, encryptedKey.length, encryptedData.length);
        return combined;
    }
    
    public String decrypt(byte[] combined) throws Exception {
        if(combined.length <= RSA_KEY_BYTES){
            throw new IllegalArgumentException("Ciphertext is too short.");
        }
        byte[] encryptedKey = Arrays.copyOf(combined, RSA_KEY_BYTES);
        byte[] encryptedData = Arrays.copyOfRange(combined, RSA_KEY_BYTES, combined.length);
        
        Cipher rsa = Cipher.getInstance("RSA");
        rsa.init(Cipher.DECRYPT_MODE, privateKey);
        SecretKey secretKey = new SecretKeySpec(rsa.doFinal(encryptedKey), "AES");
        
        Cipher aes = Cipher.getInstance("AES/ECB/PKCS5Padding");
        aes.init(Cipher.DECRYPT_MODE, secretKey);
        return new String(aes.doFinal(encryptedData), StandardCharsets.UTF_8);
    }
    
    public void loadPublicKey(byte[] keyBytes) throws Exception {
        publicKey = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(keyBytes));
    }
    
    public void loadPrivateKey(byte[] keyBytes) throws Exception {
        privateKey = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(keyBytes));
    }
    
    public PublicKey getPublicKey(){
        return publicKey;
    }
    
    public PrivateKey getPrivateKey(){
        return privateKey;
    }
}
