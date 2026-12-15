import java.util.Scanner;
import transaction.Account;
import reports.TransactionReport;

public class BankApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine();
        System.out.print("Enter Initial Balance: ");
        double bal = sc.nextDouble();

        Account acc = new Account(accNo, bal);
        TransactionReport report = new TransactionReport();

        System.out.print("Enter amount to deposit: ");
        double dep = sc.nextDouble();
        acc.deposit(dep);

        System.out.print("Enter amount to withdraw: ");
        double with = sc.nextDouble();
        acc.withdraw(with);

        report.generateReport(acc);
        sc.close();
    }
}

