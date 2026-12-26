package week_02;

/**
 *
 * @author chithanhdaica
 */
public class TranspositionCipher {
    // Khoa la thu tu doc cot, vi du 3,1,2. Phai du cac so tu 1 den n
    public static int[] parseKey(String text){
        String[] arr = text.split(",");
        int[] key = new int[arr.length];
        boolean[] used = new boolean[arr.length + 1];
        
        for(int i = 0; i < arr.length; i++){
            key[i] = Integer.parseInt(arr[i].trim());
            if(key[i] < 1 || key[i] > arr.length || used[key[i]]){
                throw new IllegalArgumentException("Invalid key");
            }
            used[key[i]] = true;
        }
        return key;
    }
    
    public static String encrypt(String text, int[] key){
        StringBuilder res = new StringBuilder();
        // van ban xep theo hang, moi hang key.length ky tu
        // nen cac ky tu cung cot cach nhau key.length vi tri
        for(int k : key){
            for(int i = k - 1; i < text.length(); i += key.length){
                res.append(text.charAt(i));
            }
        }
        return res.toString();
    }
    
    public static String decrypt(String text, int[] key){
        char[] res = new char[text.length()];
        int idx = 0;
        for(int k : key){
            for(int i = k - 1; i < text.length(); i += key.length){
                res[i] = text.charAt(idx++);
            }
        }
        return new String(res);
    }
}
