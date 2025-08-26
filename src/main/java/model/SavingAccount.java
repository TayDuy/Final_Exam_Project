package model;

public class SavingAccount extends BankAccount {
    private double depositAmount;   // saving deposit amount
    private String depositDate;     // saving deposit date
    private double interestRate;    // interest rate
    private int term;               // term in months

    public SavingAccount(int id, String accountCode, String ownerName, String createdDate,
                         double depositAmount, String depositDate, double interestRate, int term) {
        super(id, accountCode, ownerName, createdDate);
        this.depositAmount = depositAmount;
        this.depositDate = depositDate;
        this.interestRate = interestRate;
        this.term = term;
    }

    // Getters & Setters
    public double getDepositAmount() {
        return depositAmount;
    }

    public void setDepositAmount(double depositAmount) {
        this.depositAmount = depositAmount;
    }

    public String getDepositDate() {
        return depositDate;
    }

    public void setDepositDate(String depositDate) {
        this.depositDate = depositDate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getTerm() {
        return term;
    }

    public void setTerm(int term) {
        this.term = term;
    }

    // Export to CSV format
    @Override
    public String toCsv() {
        return id + "," + accountCode + "," + ownerName + "," + createdDate + ","
                + depositAmount + "," + depositDate + "," + interestRate + "," + term;
    }

    @Override
    public String toString() {
        return "SavingAccount{" +
                "id=" + id +
                ", accountCode='" + accountCode + '\'' +
                ", ownerName='" + ownerName + '\'' +
                ", createdDate='" + createdDate + '\'' +
                ", depositAmount=" + depositAmount +
                ", depositDate='" + depositDate + '\'' +
                ", interestRate=" + interestRate +
                ", term=" + term +
                '}';
    }
}
