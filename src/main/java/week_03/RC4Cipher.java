package week_03;

/**
 *
 * @author chithanhdaica
 */
public class RC4Cipher {
    private byte[] S = new byte[256];
    private byte[] T = new byte[256];
    
    public RC4Cipher(byte[] key){
        for(int i = 0; i < 256; i++){
            S[i] = (byte) i;
            T[i] = key[i % key.length];
        }
        
        int j = 0;
        for(int i = 0; i < 256; i++){
            j = (j + S[i] + T[i]) & 0xFF;
            swap(S, i, j);
        }
    }
    
    private void swap(byte[] arr, int i, int j){
        byte tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }
    
    // Mang S bi thay doi sau moi lan chay nen moi lan ma hoa/giai ma phai tao doi tuong moi
    public byte[] encrypt(byte[] plaintext){
        byte[] ciphertext = new byte[plaintext.length];
        int i = 0, j = 0;
        
        for(int k = 0; k < plaintext.length; k++){
            i = (i + 1) & 0xFF;
            j = (j + S[i]) & 0xFF;
            swap(S, i, j);
            int t = (S[i] + S[j]) & 0xFF;
            ciphertext[k] = (byte)(plaintext[k] ^ S[t]);
        }
        return ciphertext;
    }
    
    // RC4 la phep XOR nen giai ma giong ma hoa
    public byte[] decrypt(byte[] ciphertext){
        return encrypt(ciphertext);
    }
}
