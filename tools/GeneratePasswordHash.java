import java.security.SecureRandom;
import java.util.Base64;
import java.util.Arrays;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class GeneratePasswordHash {

    public static void main(String[] args) throws Exception {

        char[] password = System.console().readPassword(
            "Choose an application password: "
        );

        byte[] salt = new byte[32];
        new SecureRandom().nextBytes(salt);

        int iterations = 600000;
        String algorithm = "PBKDF2WithHmacSHA256";

        PBEKeySpec spec =
            new PBEKeySpec(password, salt, iterations, 256);

        byte[] hash = SecretKeyFactory
            .getInstance(algorithm)
            .generateSecret(spec)
            .getEncoded();

        Base64.Encoder encoder = Base64.getEncoder();

        System.out.println(
            algorithm + ":" + iterations + ":" +
            encoder.encodeToString(salt) + ":" +
            encoder.encodeToString(hash)
        );

        spec.clearPassword();
        Arrays.fill(password, (char) 0);
    }
}
