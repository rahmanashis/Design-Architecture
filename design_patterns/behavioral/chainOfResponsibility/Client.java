package design_patterns.behavioral.chainOfResponsibility;

public class Client {
    private CustomerSupportHandler handler;

    public Client(CustomerSupportHandler handler) {
        this.handler = handler;
    }

    public void raiseIssue(Issue issue) { // reference to the Issue class as an argument
        handler.handleRequest(issue);
    }
}
