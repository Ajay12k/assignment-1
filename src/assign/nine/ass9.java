package assign.nine;

import java.util.*;
import java.util.concurrent.ArrayBlockingQueue;

public class ass9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayBlockingQueue<String> printQueue = new ArrayBlockingQueue<>(3);

        System.out.println("Enter number of print jobs: ");
        int n = sc.nextInt(); sc.nextLine();
        for (int i = 0; i < n; i++) {
            String job = sc.nextLine();
            if (!printQueue.offer(job)) {
                System.out.println("queue full skipping: " + job);
            }
        }

        System.out.println("printing jobs:");
        while (!printQueue.isEmpty()) {
            System.out.println("Printed: " + printQueue.poll());
        }
    }
}
