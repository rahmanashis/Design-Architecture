package design_patterns.behavioral.chainOfResponsibility;

public class Main {
    public static void main(String[] args) {
        Client client = new Client(new Chatbot(new CustomerExecutive(new TechTeam())));
        //we can change it with new CustomerExecutive as our flexibility also changing the order of the handlers
        client.raiseIssue(new Issue("LEVEL3", "INITIATED"));
    }
}
