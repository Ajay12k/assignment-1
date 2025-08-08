package assign.seven;

import java.util.*;

class Job {
    String name;
    int urgency;
    Job(String name, int urgency) {
        this.name = name;
        this.urgency = urgency;
    }
    public String toString() {
        return name + "(urgency=" + urgency + ")";
    }
}

public class ass7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PriorityQueue<Job> pq = new PriorityQueue<>(
            (a, b) -> a.urgency != b.urgency ?
                      Integer.compare(a.urgency, b.urgency) :
                      Integer.compare(a.name.length(), b.name.length())
        );

        System.out.println("enter number of jobs: ");
        int n = sc.nextInt(); sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.print("enter job name: ");
            String name = sc.nextLine();
            System.out.print("enter urgency (1-5): ");
            int urgency = sc.nextInt(); sc.nextLine();
            pq.offer(new Job(name, urgency));
        }
        System.out.println("jobs picked by priority: " + pq);
    }
}
