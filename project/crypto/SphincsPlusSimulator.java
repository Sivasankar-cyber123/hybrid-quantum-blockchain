package crypto;

public class SphincsPlusSimulator {
    public static String sign(String data, String privateKey) {
        return CryptoUtil.applySHA256(data + privateKey); // simulate
    }

    public static boolean verify(String data, String signature, String publicKey) {
        String expected = CryptoUtil.applySHA256(data + publicKey);
        return expected.equals(signature); // simulate verify
    }
}
