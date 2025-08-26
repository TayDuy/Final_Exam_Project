package inputter;

import model.PaymentAccount;
import model.SavingAccount;

import java.util.Scanner;

public class Inputter {
    private static final Scanner sc = new Scanner(System.in);

    private static String input(String message) {
        System.out.print(message);
        return sc.nextLine();
    }

    public static SavingAccount inputSavingAccount(int nextId) {
        String accountCode = input("Enter account code: ");
        String ownerName = input("Enter owner name: ");
        String createdDate = input("Enter created date (yyyy-MM-dd): ");
        double depositAmount = Double.parseDouble(input("Enter deposit amount: "));
        String depositDate = input("Enter deposit date (yyyy-MM-dd): ");
        double interestRate = Double.parseDouble(input("Enter interest rate (%): "));
        int term = Integer.parseInt(input("Enter term (months): "));

        return new SavingAccount(nextId, accountCode, ownerName, createdDate,
                depositAmount, depositDate, interestRate, term);
    }

    public static PaymentAccount inputPaymentAccount(int nextId) {
        String accountCode = input("Enter account code: ");
        String ownerName = input("Enter owner name: ");
        String createdDate = input("Enter created date (yyyy-MM-dd): ");
        String cardNumber = input("Enter card number: ");
        double balance = Double.parseDouble(input("Enter balance: "));

        return new PaymentAccount(nextId, accountCode, ownerName, createdDate, cardNumber, balance);
    }
}
