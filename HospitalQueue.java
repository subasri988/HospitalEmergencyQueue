
import java.util.ArrayList;
public class HospitalQueue {
    private ArrayList<Patient> list = new ArrayList<>();
    public void add(Patient p) { list.add(p); }
    public void call() {
        int found = -1;
        String[] levels = {"Critical", "Serious", "Normal"};
        for (String level : levels) {
            for (int i = 0; i < list.size(); i++)
                if (list.get(i).getPriority().equals(level)) { found = i; break; }
            if (found != -1) break;
        }
        if (found == -1) System.out.println("No patients waiting");
        else list.remove(found).display();
    }
    public void display() {
        if (list.isEmpty()) System.out.println("No patients waiting");
        for (Patient p : list) p.display();
    }
}
