package week_03;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;

/**
 *
 * @author chithanhdaica
 */
public class DESCipher {
    private static final String ALGORITHM = "DES";
    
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
    
    // DES chi lay 8 byte dau cua khoa
    private static SecretKey generateKey(String secretKey) throws Exception {
        DESKeySpec keySpec = new DESKeySpec(secretKey.getBytes(StandardCharsets.UTF_8));
        return SecretKeyFactory.getInstance(ALGORITHM).generateSecret(keySpec);
    }
}
