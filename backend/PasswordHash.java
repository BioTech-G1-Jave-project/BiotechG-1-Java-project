import java.security.*;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.util.Base64;

/** Salted PBKDF2 credentials; no plaintext passwords are persisted. */
public final class PasswordHash {
    private static final SecureRandom RANDOM = new SecureRandom();
    private static final int ITERATIONS = 600_000;
    private PasswordHash() {}
    public static String create(String password) {
        if (password == null || password.length() < 12 || password.length() > 128)
            throw new IllegalArgumentException("Password must contain 12–128 characters.");
        byte[] salt = new byte[16]; RANDOM.nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt) + ":" + Base64.getEncoder().encodeToString(derive(password,salt));
    }
    public static boolean verify(String password, String stored) {
        if (password == null || password.length() > 128 || stored == null) return false;
        String[] parts = stored.split(":",-1);
        if(parts.length != 2) return false;
        try { return MessageDigest.isEqual(Base64.getDecoder().decode(parts[1]), derive(password,Base64.getDecoder().decode(parts[0]))); }
        catch(IllegalArgumentException e) { return false; }
    }
    private static byte[] derive(String password, byte[] salt) {
        PBEKeySpec spec = new PBEKeySpec(password.toCharArray(),salt,ITERATIONS,256);
        try { return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded(); }
        catch(GeneralSecurityException e) { throw new IllegalStateException("Password hashing unavailable",e); }
        finally { spec.clearPassword(); }
    }
}
