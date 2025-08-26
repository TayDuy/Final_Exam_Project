package service;

import exception.NotFoundBankAccountException;
import model.BankAccount;
import model.PaymentAccount;
import model.SavingAccount;
import utils.CsvUtils;

import java.util.ArrayList;
import java.util.List;

public class BankServiceImpl implements BankService{
    private static final String FILE_PATH = "data/bank_accounts.csv";
    private List<BankAccount> accounts = new ArrayList<>();

    public BankServiceImpl() {
        loadFromFile();
    }

    private void loadFromFile() {
        accounts.clear();
        List<String[]> rows = CsvUtils.read(FILE_PATH);
        for (String[] row : rows) {
            try {
                // SavingAccount: 8 fields
                if (row.length == 8) {
                    accounts.add(new SavingAccount(
                            Integer.parseInt(row[0]), row[1], row[2], row[3],
                            Double.parseDouble(row[4]), row[5], Double.parseDouble(row[6]), Integer.parseInt(row[7])
                    ));
                }
                // PaymentAccount: 6 fields
                else if (row.length == 6) {
                    accounts.add(new PaymentAccount(
                            Integer.parseInt(row[0]), row[1], row[2], row[3],
                            row[4], Double.parseDouble(row[5])
                    ));
                }
            } catch (Exception e) {
                System.out.println("Error parsing row: " + String.join(",", row));
            }
        }
    }

    private void saveToFile() {
        List<String> lines = new ArrayList<>();
        for (BankAccount acc : accounts) {
            lines.add(acc.toCsv());
        }
        CsvUtils.write(FILE_PATH, lines);
    }

    private int getNextId() {
        int maxId = 0;
        for (BankAccount acc : accounts) {
            if (acc.getId() > maxId) {
                maxId = acc.getId();
            }
        }
        return maxId + 1;
    }

    @Override
    public void add(BankAccount account) {
        account.setId(getNextId());
        accounts.add(account);
        saveToFile();
        System.out.println("Account added successfully!");
    }

    @Override
    public void delete(String accountCode) throws NotFoundBankAccountException {
        BankAccount toDelete = null;
        for (BankAccount acc : accounts) {
            if (acc.getAccountCode().equalsIgnoreCase(accountCode)) {
                toDelete = acc;
                break;
            }
        }
        if (toDelete == null) {
            throw new NotFoundBankAccountException("Bank account not found.");
        }
        accounts.remove(toDelete);
        saveToFile();
        System.out.println("Account deleted successfully!");
    }

    @Override
    public void display() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
        } else {
            accounts.forEach(System.out::println);
        }
    }

    @Override
    public void search(String keyword) {
        boolean found = false;
        for (BankAccount acc : accounts) {
            if (acc.getAccountCode().toLowerCase().contains(keyword.toLowerCase())
                    || acc.getOwnerName().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(acc);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No account matched with keyword: " + keyword);
        }
    }
}
