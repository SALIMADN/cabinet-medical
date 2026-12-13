package util;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

/** Les mots de passe ne sont jamais enregistrés en clair : on stocke "sel:empreinte". */
public class PasswordUtil {

    public static String hash(String motDePasse) {
        byte[] sel = new byte[16];
        new SecureRandom().nextBytes(sel);
        Base64.Encoder b64 = Base64.getEncoder();
        return b64.encodeToString(sel) + ":" + b64.encodeToString(pbkdf2(motDePasse, sel));
    }

    public static boolean verifier(String motDePasse, String stocke) {
        String[] parties = stocke.split(":");
        byte[] sel = Base64.getDecoder().decode(parties[0]);
        byte[] attendu = Base64.getDecoder().decode(parties[1]);
        return MessageDigest.isEqual(attendu, pbkdf2(motDePasse, sel));
    }

    private static byte[] pbkdf2(String motDePasse, byte[] sel) {
        try {
            PBEKeySpec spec = new PBEKeySpec(motDePasse.toCharArray(), sel, 65536, 256);
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }
}
