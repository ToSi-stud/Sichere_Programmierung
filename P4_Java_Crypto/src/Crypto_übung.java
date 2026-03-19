import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.security.SecureRandom;
import java.util.Base64;

public class Crypto_übung {
    public static void main(String[] args) {
            String plaintest = "Streng geheime Geheimnachricht";
            String key = "1234567890123456";
            SecretKeySpec skey = new SecretKeySpec(key.getBytes(), "AES");
            SecureRandom random = new SecureRandom();
            byte[] iv = new byte[16];
            random.nextBytes(iv);
            IvParameterSpec ivSpec = new IvParameterSpec(iv);

        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(Cipher.ENCRYPT_MODE, skey, ivSpec);
            byte[] ciphertext = cipher.doFinal(plaintest.getBytes());
            Base64.Encoder ec = Base64.getEncoder();
            String res = ec.encodeToString(ciphertext);
            System.out.println(res);

            cipher.init(Cipher.DECRYPT_MODE, skey, ivSpec);
            byte[] decrypted = cipher.doFinal(ciphertext);
            res = new String(decrypted);
            System.out.println(res);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
};
