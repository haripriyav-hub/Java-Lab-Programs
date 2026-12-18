import transaction.Account;
import reports.TransactionReport;

public class Program4 {
    public static void main(String[] args) {
        Account acc = new Account(1001, 5000);
        TransactionReport report = new TransactionReport();

        report.generateReport(acc);
        acc.deposit(2000);
        acc.withdraw(1500);
        acc.withdraw(10000);
        report.generateReport(acc);
    }
}
