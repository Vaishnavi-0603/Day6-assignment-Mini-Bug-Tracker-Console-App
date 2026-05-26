package models;

public class Bug extends Issue {
    private String severity;
    private String status;

    public Bug(int id, String title, String assignedTo, String severity, String status) {
        super(id, title, assignedTo);
        this.severity = severity;
        this.status = status;
    }

    public String getSeverity() { return severity; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String getType() { return "Bug"; }

    @Override
    public void displayDetails() {
        System.out.printf("[Bug] ID:%d | %s | Severity:%s | Assigned:%s | Status:%s%n",
                getId(), getTitle(), severity, getAssignedTo(), status);
    }
}
