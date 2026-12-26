package week_01;

/**
 *
 * @author chithanhdaica
 */
public class VigenereCipher {
    public static String encrypt(String text, String key){
        return vigenereCipher(text, key, true);
    }
    
    public static String decrypt(String text, String key){
        return vigenereCipher(text, key, false);
    }
    
    private static String vigenereCipher(String text, String key, boolean encrypt){
        StringBuilder res = new StringBuilder();
        key = key.toLowerCase();
        int idx = 0;
        
        for(char c : text.toCharArray()){
            if(Character.isLetter(c) && c < 128){
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                int shift = key.charAt(idx % key.length()) - 'a';
                if(!encrypt) shift = 26 - shift;
                res.append((char)((c - base + shift) % 26 + base));
                idx++; // gap chu cai moi chuyen sang ky tu khoa tiep theo
            }
            else{
                res.append(c);
            }
        }
        return res.toString();
    }
}
