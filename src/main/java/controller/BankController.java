package controller;

import exception.NotFoundBankAccountException;
import inputter.Inputter;
import model.PaymentAccount;
import model.SavingAccount;
import service.BankService;
import service.BankServiceImpl;

import java.util.Scanner;

public class BankController {
    private final BankService bankService = new BankServiceImpl();
    private final Scanner sc = new Scanner(System.in);

    public void menu() {
        while (true) {
            System.out.println("===== BANK ACCOUNT MANAGEMENT =====");
            System.out.println("1. Add new Saving Account");
            System.out.println("2. Add new Payment Account");
            System.out.println("3. Delete account by account code");
            System.out.println("4. Display all accounts");
            System.out.println("5. Search accounts");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            String choice = sc.nextLine();
            switch (choice) {
                case "1":
                    SavingAccount sa = Inputter.inputSavingAccount(0); // id sẽ tự set trong service
                    bankService.add(sa);
                    break;
                case "2":
                    PaymentAccount pa = Inputter.inputPaymentAccount(0);
                    bankService.add(pa);
                    break;
                case "3":
                    System.out.print("Enter account code to delete: ");
                    String delCode = sc.nextLine();
                    try {
                        bankService.delete(delCode);
                    } catch (NotFoundBankAccountException e) {
                        System.out.println("!!!" + e.getMessage());
                    }
                    break;
                case "4":
                    bankService.display();
                    break;
                case "5":
                    System.out.print("Enter keyword: ");
                    String keyword = sc.nextLine();
                    bankService.search(keyword);
                    break;
                case "0":
                    System.out.println("Exiting program...");
                    return;
                default:
                    System.out.println("Invalid choice, please try again.");
            }
        }
    }
}
