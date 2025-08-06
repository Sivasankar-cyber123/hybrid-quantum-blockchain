package wallet;

import crypto.CryptoUtil;

public class Wallet {
    private String privateKey;
    private String publicKey;

    public Wallet() {
        // Generate a private key (random hex string)
        this.privateKey = CryptoUtil.generatePrivateKey();
        // Generate public key as SHA-256 hash of private key (simplified)
        this.publicKey = CryptoUtil.applySHA256(privateKey);
    }

    // Getter for public key
    public String getPublicKey() {
        return publicKey;
    }

    // (Optional) Getter for private key — keep private in real apps
    public String getPrivateKey() {
        return privateKey;
    }
}
