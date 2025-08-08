package assign.ten;

import java.util.concurrent.*;
import java.util.*;

public class ass10 {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        LinkedBlockingQueue<String> queue = new LinkedBlockingQueue<>(5);

        System.out.println("Enter number of messages: ");
        int n = sc.nextInt(); sc.nextLine();
        for (int i = 0; i < n; i++) {
            String msg = sc.nextLine();
            if (!queue.offer(msg)) {
                System.out.println("queue full! Waiting");
                queue.put(msg);  
            }
        }

        System.out.println("Reading messages:");
        while (!queue.isEmpty()) {
            System.out.println("Read: " + queue.take());
        }
    }
}
