package week_04;

import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.Random;

/**
 *
 * @author chithanhdaica
 */
public class RSACipher {
    private BigInteger p, q, n, phi, e, d;
    
    public RSACipher(int bitLength){
        p = BigInteger.probablePrime(bitLength / 2, new Random());
        q = BigInteger.probablePrime(bitLength / 2, new Random());
        n = p.multiply(q);
        phi = p.subtract(BigInteger.ONE).multiply(q.subtract(BigInteger.ONE));
        
        // e phai nho hon phi va nguyen to cung nhau voi phi
        e = new BigInteger(bitLength, new Random());
        while(e.compareTo(phi) >= 0 || e.gcd(phi).compareTo(BigInteger.ONE) != 0){
            e = new BigInteger(bitLength, new Random());
        }
        
        d = e.modInverse(phi);
    }
    
    public BigInteger[] encrypt(String message){
        byte[] bytes = message.getBytes(StandardCharsets.UTF_8);
        BigInteger[] encrypted = new BigInteger[bytes.length];
        for(int i = 0; i < bytes.length; i++){
            // & 0xFF de byte am (chu co dau) thanh so tu 0 den 255
            encrypted[i] = BigInteger.valueOf(bytes[i] & 0xFF).modPow(e, n);
        }
        return encrypted;
    }
    
    public String decrypt(BigInteger[] message, BigInteger d, BigInteger n){
        byte[] bytes = new byte[message.length];
        for(int i = 0; i < message.length; i++){
            bytes[i] = message[i].modPow(d, n).byteValue();
        }
        return new String(bytes, StandardCharsets.UTF_8);
    }
    
    public BigInteger getP(){
        return p;
    }
    
    public BigInteger getQ(){
        return q;
    }
    
    public BigInteger getN(){
        return n;
    }
    
    public BigInteger getE(){
        return e;
    }
    
    public BigInteger getD(){
        return d;
    }
}
