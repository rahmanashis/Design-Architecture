package design_patterns.behavioral.chainOfResponsibility;

import jdk.jfr.internal.jfc.model.UserInterface;

// this is implementation 1 of the CustomerSupportHandler interface
public class Chatbot implements CustomerSupportHandler{
    private CustomerSupportHandler customerSupportHandler;
    //this is for forwarding the request to the next handler in the chain if the chatbot cannot handle it
    public Chatbot(CustomerSupportHandler customerSupportHandler) {
        this.customerSupportHandler = customerSupportHandler;
    }

    /* this way is tightly coupleed for simplesity
    public Chatbot() {
        this.customerSupportHandler = new CustomerExecutive(); // Next handler in the chain
    }
    */

    @Override
    public void handleRequest(Issue issue) {
        if(issue.getPriority().equals("LEVEL1")) {
            // Chatbot Logic
            System.out.println("Chatbot resolved the issue");
            issue.setStatus("SUCCESS");
        } else if(issue.getPriority().equals("LEVEL2")) {
            System.out.println("Chatbot could not resolve the issue. " +
                    "Moving to the next handler");
            issue.setStatus("PENDING");
        } else {
            System.out.println("Chatbot could not resolve the issue. " +
                    "Moving to the next handler");
            issue.setStatus("PENDING");
            customerSupportHandler.handleRequest(issue);
        }
    }
}
