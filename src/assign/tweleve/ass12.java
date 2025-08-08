package assign.tweleve;

import java.util.*;

class Patient {
    String name;
    int severity;
    long timestamp;
    Patient(String name, int severity, long timestamp) {
        this.name = name;
        this.severity = severity;
        this.timestamp = timestamp;
    }
    public String toString() {
        return name + "(severity=" + severity + ")";
    }
}

public class ass12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PriorityQueue<Patient> pq = new PriorityQueue<>(
            (a, b) -> a.severity != b.severity ?
                      Integer.compare(a.severity, b.severity) :
                      Long.compare(a.timestamp, b.timestamp)
        );

        System.out.println("Enter number of patients (<=5): ");
        int n = sc.nextInt(); sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter patient name: ");
            String name = sc.nextLine();
            System.out.print("Enter severity: ");
            int severity = sc.nextInt(); sc.nextLine();
            pq.offer(new Patient(name, severity, System.nanoTime()));
        }
        System.out.println("Treatment order: " + pq);
    }
}
