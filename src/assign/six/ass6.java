package assign.six;

import java.util.*;

public class ass6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayDeque<String> queue = new ArrayDeque<>();

        System.out.println("enter num of customers:");
        int n = sc.nextInt(); sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("enter customer name: ");
            String name = sc.nextLine();
            if (name.length() % 2 == 0) {
                queue.addFirst(name); 
            } else {
                queue.addLast(name);  
            }
        }

        System.out.println("Serving order: " + queue);
    }
}
