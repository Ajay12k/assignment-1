package assign.eight;

import java.util.*;

public class ass8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayDeque<String> chat = new ArrayDeque<>();

        System.out.println("enter number of messages: ");
        int n = sc.nextInt(); sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.print("enter message: ");
            String msg = sc.nextLine();
            if (chat.size() == 4) chat.pollFirst();
            chat.addLast(msg);
        }
        System.out.println("last 4 messages: " + chat);
    }
}
