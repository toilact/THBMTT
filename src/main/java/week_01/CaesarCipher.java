package week_01;

/**
 *
 * @author chithanhdaica
 */
public class CaesarCipher {
    public static String encrypt(String text, int key){
        return caesarCipher(text, key, true);
    }
    
    public static String decrypt(String text, int key){
        return caesarCipher(text, key, false);
    }
    
    private static String caesarCipher(String text, int key, boolean encrypt){
        StringBuilder res = new StringBuilder();
        int shift = encrypt ? key % 26 : -(key % 26);
        
        for(char c : text.toCharArray()){
            // chi dich chu cai A-Z, a-z, chu co dau giu nguyen
            if(Character.isLetter(c) && c < 128){
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                int offset = (c - base + shift) % 26;
                if(offset < 0) offset += 26;
                res.append((char)(base + offset));
            }
            else{
                res.append(c);
            }
        }
        return res.toString();
    }
}
