package assign.eleven;

import java.util.*;
import java.util.concurrent.*;

class Task {
    int id;
    Task(int id) { this.id = id; }
    public String toString() { return "Task-" + id; }
}

public class ass11{
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        LinkedBlockingQueue<Task> stage1 = new LinkedBlockingQueue<>();
        LinkedBlockingQueue<Task> stage2 = new LinkedBlockingQueue<>();

        System.out.println("Enter number of tasks: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) stage1.add(new Task(i + 1));

        while (!stage1.isEmpty()) {
            Task t = stage1.take();
            if (t.id % 2 == 0) stage2.put(t);
        }

        System.out.println("Stage 2 tasks: " + stage2);
    }
}
