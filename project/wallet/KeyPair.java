package crypto;

import java.security.SecureRandom;
import java.util.Base64;

public class KeyPair {
    public String privateKey;
    public String publicKey;

    public KeyPair() {
        // Simulate private key generation
        this.privateKey = generateRandomKey();

        // Simulate public key as a hash of the private key
        this.publicKey = CryptoUtil.applySHA256(this.privateKey);
    }

    private String generateRandomKey() {
        SecureRandom random = new SecureRandom();
        byte[] keyBytes = new byte[32]; // 256-bit key
        random.nextBytes(keyBytes);
        return Base64.getEncoder().encodeToString(keyBytes);
    }
}
