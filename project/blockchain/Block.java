package blockchain;

import java.util.*;
import crypto.CryptoUtil;

public class Block {
    private int index;
    private long timestamp;
    private List<Transaction> transactions;
    private String prevHash;
    private String hash;
    private int nonce;

    public Block(int index, long timestamp, List<Transaction> transactions, String prevHash) {
        this.index = index;
        this.timestamp = timestamp;
        this.transactions = transactions;
        this.prevHash = prevHash;
        this.hash = calculateHash();
    }

    public String calculateHash() {
        return CryptoUtil.applySHA256(index + Long.toString(timestamp) + prevHash + transactions.toString() + nonce);
    }

    // ✅ Required for mining
    public void mineBlock(int difficulty) {
        String target = new String(new char[difficulty]).replace('\0', '0');
        while (!hash.substring(0, difficulty).equals(target)) {
            nonce++;
            hash = calculateHash();
        }
    }

    // ✅ Getters required by Blockchain.java
    public String getHash() {
        return hash;
    }

    public String getPrevHash() {
        return prevHash;
    }
}
