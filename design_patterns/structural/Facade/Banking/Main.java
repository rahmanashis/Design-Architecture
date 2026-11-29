package week_1.structural.Facade.Banking;
import java.util.*;

// Subsystem 1
class AccountService {

    public void getAccountDetails(String accountId) {
        System.out.println(
                "Fetching account details for: " + accountId
        );
    }
}

// Subsystem 2
class TransferService {

    public void transferFunds(
            String fromAccount,
            String toAccount,
            double amount
    ) {
        System.out.println(
                "Transferring " + amount +
                        " from " + fromAccount +
                        " to " + toAccount
        );
    }
}

// Subsystem 3
class BillPaymentService {

    public void payBill(
            String accountId,
            String billId,
            double amount
    ) {
        System.out.println(
                "Paying bill " + billId +
                        " of amount " + amount +
                        " from account " + accountId
        );
    }
}

//create the Facade class
class BankingFacade {

    private AccountService accountService;
    private TransferService transferService;
    private BillPaymentService billPaymentService;

    public BankingFacade() {
        this.accountService = new AccountService();
        this.transferService = new TransferService();
        this.billPaymentService = new BillPaymentService();
    }

    public void getAccountDetails(String accountId) {
        accountService.getAccountDetails(accountId);
    }

    public void transferFunds(
            String fromAccount,
            String toAccount,
            double amount
    ) {
        transferService.transferFunds(
                fromAccount,
                toAccount,
                amount
        );
    }

    public void payBill(
            String accountId,
            String billId,
            double amount
    ) {
        billPaymentService.payBill(
                accountId,
                billId,
                amount
        );
    }
}

// Client code
public class Main {

    public static void main(String[] args) {

        BankingFacade bankingFacade = new BankingFacade();

        bankingFacade.getAccountDetails("123456");

        bankingFacade.transferFunds(
                "123456",
                "654321",
                100.0
        );

        bankingFacade.payBill(
                "123456",
                "BILL001",
                50.0
        );
    }
}