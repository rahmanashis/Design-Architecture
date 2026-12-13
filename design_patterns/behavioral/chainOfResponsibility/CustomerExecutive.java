package design_patterns.behavioral.chainOfResponsibility;
// this is implementation 2 of the CustomerSupportHandler interface
public class CustomerExecutive implements CustomerSupportHandler{

    private CustomerSupportHandler handler;

    // Constructor to initialize the next handler in the chain
    public CustomerExecutive(CustomerSupportHandler handler) {
        this.handler = handler;
    }

    /* this way is tightly coupleed for simplesity
    public CustomerExecutive() {
        this.handler = new TechTeam(); // Next handler in the chain
    }
     */

    @Override
    public void handleRequest(Issue issue) {
        if(issue.getPriority().equals("LEVEL2")) {
            // Executive Logic
            System.out.println("Executive resolved the issue");
            issue.setStatus("SUCCESS");
        } else if (issue.getPriority().equals("LEVEL3")) {
            System.out.println("Executive could not resolve the issue. " +
                    "Moving to the next handler");
        } else {
            System.out.println("Executive could not resolve the issue. " +
                    "Moving to the next handler");)
            issue.setStatus("PENDING");
            handler.handleRequest(issue);
        }
    }
}
