import blockchain.Blockchain;
import wallet.Wallet;
import blockchain.Transaction;

public class Main {
    public static void main(String[] args) {
        System.out.println("Genesis block created.");

        Blockchain chain = new Blockchain();

        Wallet alice = new Wallet();
        Wallet bob = new Wallet();

        Transaction tx1 = new Transaction(alice.getPublicKey(), bob.getPublicKey(), 10);
        chain.addTransaction(tx1);
        System.out.println("Transaction is valid.");

        chain.minePendingTransactions(alice.getPublicKey());
        System.out.println("Block mined!!! : " + chain.getChain().get(1).getHash());

        System.out.println("Blockchain length: " + chain.getChain().size());

        System.out.println("Press Enter to exit...");
        new java.util.Scanner(System.in).nextLine();
    }
}
