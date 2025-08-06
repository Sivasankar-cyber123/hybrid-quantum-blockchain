package blockchain;

public class Transaction {
    public String sender;
    public String recipient;
    public double amount;
    public String signature;

    public Transaction(String sender, String recipient, double amount) {
        this.sender = sender;
        this.recipient = recipient;
        this.amount = amount;
    }

    public void signTransaction(String privateKey) {
        this.signature = crypto.SphincsPlusSimulator.sign(sender + recipient + amount, privateKey);
    }

    public boolean isValid() {
        return crypto.SphincsPlusSimulator.verify(sender + recipient + amount, signature, sender);
    }
}
