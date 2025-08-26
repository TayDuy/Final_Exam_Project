package service;

import exception.NotFoundBankAccountException;
import model.BankAccount;

public interface BankService {
    void add(BankAccount account);
    void delete(String accountCode) throws NotFoundBankAccountException;
    void display();
    void search(String keyword);
}
