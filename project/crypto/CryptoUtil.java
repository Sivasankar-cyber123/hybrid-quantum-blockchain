package crypto;

import java.security.SecureRandom;

public class CryptoUtil {
    private static SecureRandom random = new SecureRandom();

    public static String applySHA256(String input) {
        // Your existing SHA-256 implementation here
        // (use MessageDigest to hash the input string)
        // For example:
        try {
            java.security.MessageDigest digest = java.security.MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(input.getBytes("UTF-8"));
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // Add this method
    public static String generatePrivateKey() {
        byte[] bytes = new byte[32]; // 256 bits
        random.nextBytes(bytes);
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) sb.append('0');
            sb.append(hex);
        }
        return sb.toString();
    }
}
