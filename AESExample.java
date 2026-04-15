import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

public class AESExample {
    public static void main(String[] args) {
        try {
            String plaintext = "HelloWorld12345";
            String keyString = "MySecretKey12345";

            // Create key
            SecretKeySpec key = new SecretKeySpec(keyString.getBytes(), "AES");

            // Create cipher
            Cipher cipher = Cipher.getInstance("AES");

            // Initialize for encryption
            cipher.init(Cipher.ENCRYPT_MODE, key);

            // Encrypt
            byte[] encryptedBytes = cipher.doFinal(plaintext.getBytes());

            // Convert to Base64
            String encryptedText = Base64.getEncoder().encodeToString(encryptedBytes);

            System.out.println("Original Text: " + plaintext);
            System.out.println("Encrypted Text: " + encryptedText);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}