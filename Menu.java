
import java.util.Scanner;
public class Menu {
    public static void run(HospitalQueue queue) {
        Scanner input = new Scanner(System.in);
        while (true) {
            System.out.println("1 Add  2 Call  3 Waiting  4 Exit");
            switch (input.nextInt()) {
            case 1:
                String name = input.next(), priority = input.next();
                queue.add(new Patient(name, priority));
                break;
            case 2: queue.call(); break;
            case 3: queue.display(); break;
            case 4: input.close(); return;
            }
        }
    }
}
