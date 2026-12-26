package week_03;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/**
 *
 * @author chithanhdaica
 */
public class AESCipher {
    private static final String ALGORITHM = "AES";
    private static final String ENCRYPTION_KEY = "encryptionKey";
    
    public static String encrypt(String plaintext, String secretKey) throws Exception {
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.ENCRYPT_MODE, generateKey(secretKey));
        byte[] encrypted = cipher.doFinal(plaintext.getBytes(StandardCharsets.UTF_8));
        return Base64.getEncoder().encodeToString(encrypted);
    }
    
    public static String decrypt(String ciphertext, String secretKey) throws Exception {
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.DECRYPT_MODE, generateKey(secretKey));
        byte[] decrypted = cipher.doFinal(Base64.getDecoder().decode(ciphertext));
        return new String(decrypted, StandardCharsets.UTF_8);
    }
    
    // Khoa AES phai dai 16, 24 hoac 32 byte
    private static SecretKey generateKey(String secretKey){
        return new SecretKeySpec(secretKey.getBytes(StandardCharsets.UTF_8), ALGORITHM);
    }
    
    public static String generateRegistrationKey(String username, String password){
        return username + ":" + password + ":" + ENCRYPTION_KEY;
    }
    
    public static void saveRegistrationKeyToFile(String registrationKey, String filename) throws IOException {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))){
            oos.writeObject(registrationKey);
        }
    }
    
    public static String readRegistrationKeyFromFile(String filename) throws IOException, ClassNotFoundException {
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))){
            return (String) ois.readObject();
        }
    }
}
