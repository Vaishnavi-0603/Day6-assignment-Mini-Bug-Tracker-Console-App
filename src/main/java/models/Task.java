package models;

public class Task extends Issue {
    private int estimatedHours;

    public Task(int id, String title, String assignedTo, int estimatedHours) {
        super(id, title, assignedTo);
        this.estimatedHours = estimatedHours;
    }

    public int getEstimatedHours() { return estimatedHours; }

    @Override
    public String getType() { return "Task"; }

    @Override
    public void displayDetails() {
        System.out.printf("[Task] ID:%d | %s | Assigned:%s | EstHours:%d%n",
                getId(), getTitle(), getAssignedTo(), estimatedHours);
    }
}
