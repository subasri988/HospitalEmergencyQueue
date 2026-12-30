
public class Patient {
    private String name, priority;

    public Patient(String name, String priority) {
        this.name = name;
        this.priority = priority;
    }
    public void display() {
        System.out.println(name + "-" + priority);
    }
    public String getPriority() {
        return priority;
    }
}
