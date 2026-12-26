package week_02;

/**
 *
 * @author chithanhdaica
 */
public class AutokeyCipher {
    public static String encrypt(String text, String key){
        return autokeyCipher(text, key, true);
    }
    
    public static String decrypt(String text, String key){
        return autokeyCipher(text, key, false);
    }
    
    private static String autokeyCipher(String text, String key, boolean encrypt){
        StringBuilder res = new StringBuilder();
        // khoa mo rong = khoa + cac chu cai cua ban ro
        StringBuilder fullKey = new StringBuilder(key.toUpperCase());
        int idx = 0;
        
        for(char c : text.toUpperCase().toCharArray()){
            if(c >= 'A' && c <= 'Z'){
                int shift = fullKey.charAt(idx++) - 'A';
                if(!encrypt) shift = 26 - shift;
                char ch = (char)((c - 'A' + shift) % 26 + 'A');
                res.append(ch);
                fullKey.append(encrypt ? c : ch);
            }
            else{
                res.append(c);
            }
        }
        return res.toString();
    }
}
