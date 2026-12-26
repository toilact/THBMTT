package week_02;

/**
 *
 * @author chithanhdaica
 */
public class RailFenceCipher {
    public static String encrypt(String text, int key){
        if(key <= 1 || key >= text.length()) {
            return text;
        }
        
        char[] chars = text.toCharArray();
        char[] res = new char[chars.length];
        int cycle = 2 * key - 2;
        int idx = 0;
        
        for(int i = 0; i < key; i++){
            for(int j = 0; i + j < chars.length; j+= cycle){
                res[idx++] = chars[i + j];
                if(i != 0 && i != key - 1 && j + cycle - i < chars.length){
                    res[idx++] = chars[j + cycle - i];
                }
            }
        }
        return new String(res);
    }
    
    
    public static String decrypt(String text, int key){
        if(key <= 1 || key >= text.length()) {
            return text;
        }
        
        char[] chars = text.toCharArray();
        char[] res = new char[chars.length];
        int cycle = 2 * key - 2;
        int idx = 0;
        
        for(int i = 0; i < key; i++){
            for(int j = 0; i + j < chars.length; j+= cycle){
                res[i + j] = chars[idx++];
                if(i != 0 && i != key - 1 && j + cycle - i < chars.length){
                    res[j + cycle - i] = chars[idx++];
                }
            }
        }
        return new String(res);
    }
}
