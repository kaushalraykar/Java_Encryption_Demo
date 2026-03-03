import org.apache.commons.ssl.OpenSSL;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.Base64;
import java.util.logging.Logger;
public class AesEncryption {

    private static final Logger LOGGER = Logger.getLogger(AesEncryption.class.getName());
    private static final String CIPHER = "AES256";
    private static final String SECRET_KEY = "SECRET_1SECRET_2SECRET_3";

    private static volatile AesEncryption instance;

    private AesEncryption() {}

    public static AesEncryption getInstance() {
        if (instance == null) {
            synchronized (AesEncryption.class) {
                if (instance == null) {
                    instance = new AesEncryption();
                }
            }
        }
        return instance;
    }

    public String encryptEncode(String fromClass, String plainStr, String key) {
        try {
            ByteArrayInputStream dataStream = new ByteArrayInputStream(plainStr.getBytes(StandardCharsets.UTF_8));
            byte[] encryptedDataBytes = OpenSSL.encrypt(CIPHER, key.getBytes(), dataStream, true).readAllBytes();
            String encryptedDataBase64 = Base64.getEncoder().encodeToString(encryptedDataBytes);
            return encryptedDataBase64;

        } catch (IOException | GeneralSecurityException e) {
            LOGGER.warning("[" + fromClass + "] Encryption failed: " + e.getMessage());
            return plainStr;
        }
    }

    public String decryptDecode(String fromClass, String cipherText, String key) {
        try {

            byte[] encryptedDataBytes = Base64.getDecoder().decode(cipherText);
            ByteArrayInputStream dataStream = new ByteArrayInputStream(encryptedDataBytes);
            byte[] decryptedBytes = OpenSSL.decrypt(CIPHER, key.getBytes(StandardCharsets.UTF_8), dataStream).readAllBytes();
            String decryptedText = new String(decryptedBytes, StandardCharsets.UTF_8);
            return decryptedText;

        } catch (IOException | GeneralSecurityException e) {
            LOGGER.warning("[" + fromClass + "] Decryption failed: " + e.getMessage());
            return cipherText;
        }
    }

}