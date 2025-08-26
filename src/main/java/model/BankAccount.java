package model;

public abstract class BankAccount {
    protected int id;                  // auto-increment account ID
    protected String accountCode;      // account code
    protected String ownerName;        // account holder name
    protected String createdDate;      // account creation date (yyyy-MM-dd)

    public BankAccount(int id, String accountCode, String ownerName, String createdDate) {
        this.id = id;
        this.accountCode = accountCode;
        this.ownerName = ownerName;
        this.createdDate = createdDate;
    }

    // Getters & Setters
    public int getId() {
        return id;
    }

    public String getAccountCode() {
        return accountCode;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setAccountCode(String accountCode) {
        this.accountCode = accountCode;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    // Abstract method: subclasses (SavingAccount, PaymentAccount) must implement
    public abstract String toCsv();

    @Override
    public String toString() {
        return "BankAccount{" +
                "id=" + id +
                ", accountCode='" + accountCode + '\'' +
                ", ownerName='" + ownerName + '\'' +
                ", createdDate='" + createdDate + '\'' +
                '}';
    }

}
