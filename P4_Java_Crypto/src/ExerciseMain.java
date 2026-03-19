import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.ByteArrayOutputStream;
import java.security.*;
import java.util.Arrays;
import java.util.Base64;

public class ExerciseMain {

    protected static String toHexString(byte[] data, int offset) {
        //sorgt dafÃ¼r das Offset immer gÃ¼ltig ist. Wenn Offset negativ ist
        if (offset <0) {
            //wird Offset auf 0 gesetzt
            offset=0;
        }

        //erzeugt StringBuilder-Objekt, um Hexadezimal-String schrittweise aufzubauen
        //effizienter als Verkettung von Strings mit Plus-Operator
        StringBuilder sb = new StringBuilder();

        //geht durch jedes Byte im Byte-Array
        for (int i=0; i<data.length; i++) {
            //jedes Byte wird in zweistelligen Hexadezimalwert umgewandelt
            sb.append(String.format("%02X", data[i]));
            //wenn Offset grÃ¶ÃŸer 0 ist und aktuelle Position (i+1) kleiner als die LÃ¤nge von data und Offset an aktueller Position (i+1) teilbar ist
            if ((offset >0) && (i+1<data.length) && ((i+1) % offset == 0)) {
                //fÃ¼gt Leerzeichen hinzu
                sb.append(" ");
            }
        }
        //gibt Hexadezimal-String zurÃ¼ck
        return sb.toString();
    }

    // Print a nice headline/separator.
    protected static void printHeadline(String headline, String symbol) {
        int width=130;
        String s = symbol;

        if (s.length() != 1) {
            s = " ";
        }
        System.out.println();
        System.out.println(s.repeat(width));
        System.out.println(s + " " + headline);
        System.out.println(s.repeat(width));
        System.out.println();
    }

    protected static void printHeadline(String headline) {
        printHeadline(headline, "=");
    }

    protected static void aufgabe1() {
        printHeadline("Aufgabe 1: Kryptografische Hash-Funktionen.");

        try {
            /*******************************************************************
             * Teilaufgabe a
             *******************************************************************/
            String m1 = "Kryptographie ";
            String m2 = "macht ";
            String m3 = "Spass!!!";

            MessageDigest md = MessageDigest.getInstance("SHA-256");
            md.reset();
            md.update(m1.getBytes());
            md.update(m2.getBytes());
            md.update(m3.getBytes());
            byte[] digest = md.digest();
            System.out.println("Message: " + m1 + m2 + m3);
            System.out.println("Digest: " + toHexString(digest, 2));

            /*******************************************************************
             * Teilaufgabe b
             *******************************************************************/
            // Nachricht erneut Hashen, dann die beiden Hashes auf gleichheit Prüfe
            // gleich -> erfolgrich Verifiziert
            // ungleich -> Verifizierung nicht erfolgreich
            md.reset(); // md leeren
            md.update(m1.getBytes());
            md.update(m2.getBytes());
            md.update(m3.getBytes());
            byte[] verify = md.digest();
            System.out.println("Message: " + m1 + m2 + m3);
            System.out.println("Verify: " + toHexString(verify, 2));
            // vergleichen mit bereitgestellter Funktion
            boolean result = MessageDigest.isEqual(digest, verify); // siehe Java Doku
            if (result) {
                System.out.println("HURAAA die Verifizierung war erfolgreich");
            }
            else {
                System.out.println("Verifizierung fehlgeschlagen");
                System.out.println("Message wurde ge Catch me if you cant");
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected static void aufgabe2() {
        printHeadline("Aufgabe 2: Symmetrische VerschlÃ¼sselung.");

        try {
            /*******************************************************************
             * Teilaufgabe a
             *******************************************************************/
            // Anlegen des Strings und des Initialisierungsverktors
            String plaintext = "Streng geheime Geheimnachricht";
            String key = "1234567890123456";
            SecretKeySpec skey = new SecretKeySpec(key.getBytes(), "AES");
            SecureRandom random = new SecureRandom();
            byte[] iv = new byte[16];
            random.nextBytes(iv);
            IvParameterSpec ivSpec = new IvParameterSpec(iv);
            // Verschlüsseln
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(Cipher.ENCRYPT_MODE, skey, ivSpec);
            byte[] ciphertext = cipher.doFinal(plaintext.getBytes());
            ByteArrayOutputStream os = new ByteArrayOutputStream();
            os.write(iv);
            os.write(ciphertext);
            Base64.Encoder ec = Base64.getEncoder();
            String res = ec.encodeToString(os.toByteArray());
            System.out.println("Plaintext without encryption: " + plaintext);
            System.out.println("Message: " + res);

            /*******************************************************************
             * Teilaufgabe b
             *******************************************************************/
            // Initialisierungsvektor extrahieren
            //zunächst Resusltat wieder decoden um die korrekten bytearrays zu bekommen
            Base64.Decoder dec = Base64.getDecoder();
            byte[] bytemessage =  dec.decode(res);
            // iv (16 byte) extrahieren
            byte[] Div = Arrays.copyOfRange(bytemessage,0,16);
            //"Texteil" der Nachricht (res) Extrahieren
            byte[] bytecipher = Arrays.copyOfRange(bytemessage,16,bytemessage.length);
            // neuen iv initialisieren
            IvParameterSpec ivSpec2 = new IvParameterSpec(Div);
            // Entschlüsseln und ausgabe des Plaintext
            Cipher cipher2 = Cipher.getInstance("AES/CBC/PKCS5Padding");
            // Klasse cipher im Verschlüsselungsmodus initialisieren
            cipher2.init(Cipher.DECRYPT_MODE, skey, ivSpec2);
            // Entschlüsseln
            byte[] plaintextdecryptet = cipher2.doFinal(bytecipher);
            String resplain = new String(plaintextdecryptet);
            System.out.println("Plaintext: " + resplain);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    protected static void aufgabe3() {
        printHeadline("Aufgabe 3: Asymmetrische VerschlÃ¼sselung.");

        try {
            /*******************************************************************
             * Teilaufgabe a
             *******************************************************************/
            // Schlüsselgenerierung
            int keysize = 2000;
            KeyPairGenerator kpg = KeyPairGenerator.getInstance("RSA");
            kpg.initialize(keysize);
            KeyPair rsaKeyPair = kpg.generateKeyPair();
            // Verschlüsselung
            String plainText = "Kryptographie macht immer noch Spass!!!";
            PublicKey publicKey = rsaKeyPair.getPublic(); // laden des Öffentlichen Schlüssels
            Cipher cipher = Cipher.getInstance("RSA");
            cipher.init(Cipher.ENCRYPT_MODE, publicKey);
            byte[] ciphertext = cipher.doFinal(plainText.getBytes());
            Base64.Encoder ec = Base64.getEncoder();
            String res = ec.encodeToString(ciphertext);
            System.out.println("Cyphertext: " + res);
            /*******************************************************************
             * Teilaufgabe b
             *******************************************************************/
            // privaten Schlüssel laden
            PrivateKey privateKey = rsaKeyPair.getPrivate();
            Cipher cipher2 = Cipher.getInstance("RSA");
            // Cipher Klasse im decrypt mode initialisieren
            cipher2.init(Cipher.DECRYPT_MODE, privateKey);
            byte[] plaintext = cipher2.doFinal(ciphertext);
            String resplain = new String(plaintext);
            System.out.println("Plaintext: " + resplain);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected static void aufgabe4() {
        printHeadline("Aufgabe 4: Digitale Signaturen.");

        try {
            /*******************************************************************
             * Teilaufgabe a
             *******************************************************************/
            //Schlüsselpaar anlegen
            int keysize = 2000;
            KeyPairGenerator kpg = KeyPairGenerator.getInstance("RSA");
            kpg.initialize(keysize);
            KeyPair rsaKeyPair = kpg.generateKeyPair();

            String plainText = "Kryptographie macht immer noch Spass!!!";
            PrivateKey privateKey = rsaKeyPair.getPrivate(); // private Key für Signatur laden
            Signature signature = Signature.getInstance("SHA256withRSA");
            signature.initSign(privateKey);
            signature.update(plainText.getBytes());
            byte [] sig = signature.sign();
            Base64.Encoder ec = Base64.getEncoder();
            String res = ec.encodeToString(sig);
            System.out.println("Signed Text: " + res);
            /*******************************************************************
             * Teilaufgabe b
             *******************************************************************/
            PublicKey publicKey = rsaKeyPair.getPublic(); // public key für Verifikation
            signature.initVerify(publicKey); // siehe Java Doku
            signature.update(plainText.getBytes());
            boolean result = signature.verify(sig); // siehe Java Doku
            if (result) {
                System.out.println("Signature verified");
                System.out.println("Die Nachricht hat die Zeit überdauert. Wir lesen denselben Brief.");
            }
            else {
                System.out.println("Warte! Irgendetwas hat sich verändert. Ich bin nicht mehr am Haus am See.");
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static void main(String[] args) throws Exception {

        aufgabe1();
        aufgabe2();
        aufgabe3();
        aufgabe4();

    }
}
