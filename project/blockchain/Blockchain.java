package blockchain;

import java.util.*;
import consensus.ProofOfStake;

public class Blockchain {
    private List<Block> chain = new ArrayList<>();
    private List<Transaction> pendingTransactions = new ArrayList<>();
    private ProofOfStake consensus = new ProofOfStake();

    public Blockchain() {
        chain.add(createGenesisBlock());
    }

    private Block createGenesisBlock() {
        return new Block(0, System.currentTimeMillis(), new ArrayList<>(), "0");
    }

    public void addTransaction(Transaction tx) {
        if (tx != null && tx.isValid()) {
            pendingTransactions.add(tx);
        }
    }

    public void minePendingTransactions(String minerAddress) {
        Block newBlock = new Block(chain.size(), System.currentTimeMillis(), new ArrayList<>(pendingTransactions), chain.get(chain.size() - 1).getHash());
        newBlock.mineBlock(consensus.getDifficulty());
        chain.add(newBlock);
        pendingTransactions.clear();
    }

    public boolean isChainValid() {
        for (int i = 1; i < chain.size(); i++) {
            Block curr = chain.get(i);
            Block prev = chain.get(i - 1);

            if (!curr.getHash().equals(curr.calculateHash()) || !curr.getPrevHash().equals(prev.getHash())) {
                return false;
            }
        }
        return true;
    }

    // ✅ Add this method
    public List<Block> getChain() {
        return chain;
    }
}
