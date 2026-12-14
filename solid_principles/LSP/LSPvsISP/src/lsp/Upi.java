package LSP.LSPvsISP.src.lsp;

public class Upi implements Payment {
    @Override
    public void pay(Double amount) {
        System.out.println("liskov.Upi Payment Done");
    }
}
