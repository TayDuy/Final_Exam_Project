package model;

public class PaymentAccount extends BankAccount {
    private String cardNumber;   // card number
    private double balance;      // account balance

    public PaymentAccount(int id, String accountCode, String ownerName, String createdDate,
                          String cardNumber, double balance) {
        super(id, accountCode, ownerName, createdDate);
        this.cardNumber = cardNumber;
        this.balance = balance;
    }

    // Getters & Setters
    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    // Export to CSV format
    @Override
    public String toCsv() {
        return id + "," + accountCode + "," + ownerName + "," + createdDate + ","
                + cardNumber + "," + balance;
    }

    @Override
    public String toString() {
        return "PaymentAccount{" +
                "id=" + id +
                ", accountCode='" + accountCode + '\'' +
                ", ownerName='" + ownerName + '\'' +
                ", createdDate='" + createdDate + '\'' +
                ", cardNumber='" + cardNumber + '\'' +
                ", balance=" + balance +
                '}';
    }
}
