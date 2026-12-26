package week_04;

import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.spec.*;
import javax.crypto.Cipher;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.spec.IESParameterSpec;

/**
 *
 * @author chithanhdaica
 */
public class ECCCipher {
    private static final String EC_ALGORITHM = "EC";
    private static final String ECC_CIPHER_ALGORITHM = "ECIES";
    
    static {
        Security.addProvider(new BouncyCastleProvider());
    }
    
    public static KeyPair generateKeyPair() throws Exception {
        KeyPairGenerator keyGen = KeyPairGenerator.getInstance(EC_ALGORITHM, "BC");
        keyGen.initialize(new ECGenParameterSpec("secp256r1"), new SecureRandom());
        return keyGen.generateKeyPair();
    }
    
    public static byte[] encrypt(String plaintext, PublicKey publicKey) throws Exception {
        Cipher cipher = Cipher.getInstance(ECC_CIPHER_ALGORITHM, "BC");
        cipher.init(Cipher.ENCRYPT_MODE, publicKey, new IESParameterSpec(null, null, 128));
        return cipher.doFinal(plaintext.getBytes(StandardCharsets.UTF_8));
    }
    
    public static String decrypt(byte[] ciphertext, PrivateKey privateKey) throws Exception {
        Cipher cipher = Cipher.getInstance(ECC_CIPHER_ALGORITHM, "BC");
        cipher.init(Cipher.DECRYPT_MODE, privateKey, new IESParameterSpec(null, null, 128));
        return new String(cipher.doFinal(ciphertext), StandardCharsets.UTF_8);
    }
    
    public static PublicKey loadPublicKey(byte[] keyBytes) throws Exception {
        return KeyFactory.getInstance(EC_ALGORITHM, "BC").generatePublic(new X509EncodedKeySpec(keyBytes));
    }
    
    public static PrivateKey loadPrivateKey(byte[] keyBytes) throws Exception {
        return KeyFactory.getInstance(EC_ALGORITHM, "BC").generatePrivate(new PKCS8EncodedKeySpec(keyBytes));
    }
}
