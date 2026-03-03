
import java.security.SecureRandom;

public class Main {

    public static void main(String[] args) {
        String staticKey = "VyoBelE6H68z9cpKXuQQlZGL";
        AesEncryption aesEncryption = AesEncryption.getInstance();
        String plainText = "Jay Siya Ram Mauli";

        System.out.println("Data Before Encryption----" + plainText);

        // generate dynamic key
        String dynamicKey = generateKey();
        System.out.println("DynamicKey----" + dynamicKey);

        //encrypt actual data using dynamic key
        java.lang.String encryptedData = aesEncryption.encryptEncode(Main.class.getSimpleName(), plainText, dynamicKey);
        System.out.println("Encrypted Data----" + encryptedData);

        // encrypt dynamic key using static key
        java.lang.String encryptedDynamicKey = aesEncryption.encryptEncode(Main.class.getSimpleName(), dynamicKey, staticKey);
        System.out.println("Encrypted DynamicKey----" + encryptedDynamicKey);

        // decrypt dynamic key using static key
        String decryptedDynamicKey = aesEncryption.decryptDecode(Main.class.getSimpleName(), encryptedDynamicKey, staticKey);
        System.out.println("Decrypted DynamicKey-----" + decryptedDynamicKey);

        //decrypt actual data using dynamic key
        String decryptedData = aesEncryption.decryptDecode(Main.class.getSimpleName(), encryptedData, decryptedDynamicKey);
        System.out.println("Decrypted Data-----" + decryptedData);

    }

    public static String generateKey() {
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        SecureRandom random = new SecureRandom();
        StringBuilder key = new StringBuilder(24);
        for (int i = 0; i < 24; i++) {
            key.append(characters.charAt(random.nextInt(characters.length())));
        }
        return key.toString();
    }
}