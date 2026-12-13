package design_patterns.behavioral.chainOfResponsibility;
//this is handler interface which will be implemented by the concrete handlers

public interface CustomerSupportHandler {
    void handleRequest(Issue issue); //takes a reference of te issue class as an argument
    @Override
    public void handleRequest(Issue issue) {
        if (issue.getPriority().equals("LEVEL 2")) {
            System.out.println("Customer Executive is handling the issue.");
        } else if (issue.getPriority().equals("LEVEL 3")) {
            System.out.println("Tech Team is handling the issue.");
        } else {
            System.out.println("Chatbot is handling the issue.");
        }
    }
}