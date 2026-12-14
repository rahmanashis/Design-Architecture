package design_patterns.behavioral.chainOfResponsibility;

public class Issue {
    private String priority;
    private String status;

    //now create a Constructor to initialize the Issue object with priority and status
    public Issue(String priority, String status) {
        this.priority = priority;
        this.status = status;
    }

    // Getters and Setters for priority and status
    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
