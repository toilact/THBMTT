package week_02;

import java.util.*;

/**
 *
 * @author chithanhdaica
 */
public class PlayfairCipher {
    private static final int MAXN = 5;
    private static char[][] matrix = new char[MAXN][MAXN];
    
    // Viet hoa, doi J thanh I, bo cac ky tu khong phai chu cai
    private static String chuanHoa(String text){
        return text.toUpperCase().replace('J', 'I').replaceAll("[^A-Z]", "");
    }
    
    public static void buildMatrix(String key){
        boolean[] used = new boolean[26];
        used['J' - 'A'] = true;
        
        StringBuilder s = new StringBuilder();
        for(char c : chuanHoa(key).toCharArray()){
            if(!used[c - 'A']){
                used[c - 'A'] = true;
                s.append(c);
            }
        }
        
        int idx = 0, id = 0;
        for(int i = 0; i < MAXN; i++){
            for(int j = 0; j < MAXN; j++){
                if(idx < s.length()){
                    matrix[i][j] = s.charAt(idx++);
                }
                else{
                    // het khoa thi dien cac chu cai chua dung
                    while(used[id]) id++;
                    matrix[i][j] = (char)(id + 'A');
                    used[id] = true;
                }
            }
        }
    }
    
    public static String getKeyMatrixAsString(String key){
        buildMatrix(key);
        StringBuilder s = new StringBuilder();
        for(int i = 0; i < MAXN; i++){
            for(int j = 0; j < MAXN; j++){
                s.append(matrix[i][j]).append(" ");
            }
            s.append("\n");
        }
        return s.toString();
    }
    
    // Ky tu chen them: binh thuong la X, neu chu dung truoc la X thi dung Z
    private static char kyTuChen(char c){
        return (c == 'X') ? 'Z' : 'X';
    }
    
    public static List<String> splitString(String text){
        String s = chuanHoa(text);
        List<String> list = new ArrayList<>();
        int i = 0;
        while(i < s.length()){
            char a = s.charAt(i);
            if(i + 1 < s.length() && s.charAt(i + 1) != a){
                list.add("" + a + s.charAt(i + 1));
                i += 2;
            }
            else{
                // hai chu giong nhau hoac con le 1 chu
                list.add("" + a + kyTuChen(a));
                i++;
            }
        }
        return list;
    }
    
    public static Pair findIdx(char c){
        for(int i = 0; i < MAXN; i++){
            for(int j = 0; j < MAXN; j++){
                if(matrix[i][j] == c){
                    return new Pair(i, j);
                }
            }
        }
        return null;
    }
    
    // step = 1 la ma hoa, step = 4 la giai ma (lui 1 o trong vong 5)
    private static String doiCap(String s, int step){
        Pair a = findIdx(s.charAt(0));
        Pair b = findIdx(s.charAt(1));
        
        if(a.i == b.i){
            a.j = (a.j + step) % MAXN;
            b.j = (b.j + step) % MAXN;
        }
        else if(a.j == b.j){
            a.i = (a.i + step) % MAXN;
            b.i = (b.i + step) % MAXN;
        }
        else{
            int tmp = a.j;
            a.j = b.j;
            b.j = tmp;
        }
        return "" + matrix[a.i][a.j] + matrix[b.i][b.j];
    }
    
    public static String encrypt(String text, String key){
        buildMatrix(key);
        StringBuilder res = new StringBuilder();
        for(String s : splitString(text)){
            res.append(doiCap(s, 1));
        }
        return res.toString();
    }
    
    public static String decrypt(String text, String key){
        buildMatrix(key);
        String s = chuanHoa(text);
        
        StringBuilder tmp = new StringBuilder();
        for(int i = 0; i < s.length(); i += 2){
            tmp.append(doiCap(s.substring(i, i + 2), 4));
        }
        
        // bo ky tu da chen luc ma hoa
        StringBuilder res = new StringBuilder();
        for(int i = 0; i < tmp.length(); i += 2){
            char a = tmp.charAt(i), b = tmp.charAt(i + 1);
            boolean cuoi = i + 2 >= tmp.length();
            res.append(a);
            if(b != kyTuChen(a) || (!cuoi && tmp.charAt(i + 2) != a)){
                res.append(b);
            }
        }
        return res.toString();
    }
}
