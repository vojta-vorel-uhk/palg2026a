package palg.Cviko12;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class Uloha02
{
    public static void main(String[] args) throws NoSuchAlgorithmException
    {
        String heslo1 = "12346_Jarda1985";
        var hash1 = encrypt(heslo1, "MD5");
        var hash2 = encrypt(heslo1, "SHA256");
        System.out.println(hash1);
        System.out.println(hash2);
        // TODO 2
        //  Vyzkoušej zahashování nějakého stringu algoritmem MD5 a algoritmem SHA256
        //  (vypiš původní string i jeho hash)
    }

    public static String encrypt(String input, String algorithm) throws NoSuchAlgorithmException
    {
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        byte[] bytes = messageDigest.digest(input.getBytes());
        return bytesToHex(bytes);
    }

    public static String bytesToHex(byte[] bytes)
    {
        StringBuilder stringBuilder = new StringBuilder();
        for(var b:bytes){
           stringBuilder.append(String.format("%02x",b));
        }
        return stringBuilder.toString();
    }
}
