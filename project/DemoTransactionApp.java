import java.util.Scanner;
import blockchain.Blockchain;
import blockchain.Transaction;
import wallet.Wallet;

public class DemoTransactionApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Create wallets for Alice and Bob
        Wallet alice = new Wallet();
        Wallet bob = new Wallet();

        System.out.println("=== Quantum-Resistant Blockchain Demo ===");
        System.out.println("Alice Public Key: " + alice.getPublicKey());
        System.out.println("Bob Public Key: " + bob.getPublicKey());

        Blockchain chain = new Blockchain();
        System.out.println("Genesis block created.");

        while (true) {
            System.out.print("\nEnter amount Alice wants to send to Bob (or type 'exit' to quit): ");
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("exit")) {
                break;
            }
            try {
                double amount = Double.parseDouble(input);

                Transaction tx = new Transaction(alice.getPublicKey(), bob.getPublicKey(), amount);
                chain.addTransaction(tx);

                System.out.println("Transaction added: Alice -> Bob : " + amount);

                chain.minePendingTransactions(alice.getPublicKey());
                System.out.println("Block mined. Blockchain length: " + chain.getChain().size());

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }

        System.out.println("Exiting Demo. Final blockchain length: " + chain.getChain().size());
        scanner.close();
    }
}
