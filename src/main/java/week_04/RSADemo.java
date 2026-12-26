package week_04;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigInteger;

/**
 *
 * @author chithanhdaica
 */
public class RSADemo {
    public static void main(String[] args) throws IOException {
        int bitLength = 2048;
        RSACipher rsa = new RSACipher(bitLength);
        
        System.out.println("Do dai bit: " + bitLength);
        System.out.println();
        System.out.println("Qua trinh tu sinh p va q");
        System.out.println("p: " + rsa.getP().toString(16).toUpperCase());
        System.out.println("q: " + rsa.getQ().toString(16).toUpperCase());
        System.out.println();
        System.out.println("Cap khoa cong khai (n, e): ");
        System.out.println("n: " + rsa.getN().toString(16).toUpperCase());
        System.out.println("e: " + rsa.getE().toString(16).toUpperCase());
        System.out.println();
        System.out.println("Cap khoa bi mat (n, d): ");
        System.out.println("n: " + rsa.getN().toString(16).toUpperCase());
        System.out.println("d: " + rsa.getD().toString(16).toUpperCase());
        System.out.println();
        
        System.out.print("Nhap ban ro: ");
        String plaintext = new BufferedReader(new InputStreamReader(System.in)).readLine();
        BigInteger[] ciphertext = rsa.encrypt(plaintext);
        
        System.out.print("Ban ma: ");
        
        for(BigInteger c : ciphertext){
            System.out.print(c.toString(16).toUpperCase());
            System.out.print(" ");
        }
        
        System.out.println();
        
        String recoveredPlaintext = rsa.decrypt(ciphertext, rsa.getD(), rsa.getN());
        System.out.println("Ban ro sau khi giai ma: " + recoveredPlaintext);
    }
}
