package week_03;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import org.bouncycastle.crypto.engines.TwofishEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

/**
 *
 * @author chithanhdaica
 */
public class TwofishCipher {
    public static byte[] encrypt(String plaintext, byte[] key, byte[] iv) throws Exception {
        return process(true, plaintext.getBytes(StandardCharsets.UTF_8), key, iv);
    }
    
    public static String decrypt(byte[] ciphertext, byte[] key, byte[] iv) throws Exception {
        return new String(process(false, ciphertext, key, iv), StandardCharsets.UTF_8);
    }
    
    // Khoa dai 16, 24 hoac 32 byte, IV dai 16 byte
    private static byte[] process(boolean encrypt, byte[] input, byte[] key, byte[] iv) throws Exception {
        PaddedBufferedBlockCipher cipher =
                new PaddedBufferedBlockCipher(new CBCBlockCipher(new TwofishEngine()));
        cipher.init(encrypt, new ParametersWithIV(new KeyParameter(key), iv));
        
        byte[] output = new byte[cipher.getOutputSize(input.length)];
        int len = cipher.processBytes(input, 0, input.length, output, 0);
        len += cipher.doFinal(output, len);
        return Arrays.copyOf(output, len); // bo phan thua cua mang
    }
}
