package assign.three;

import java.util.*;

public class ass3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayDeque<String> searches = new ArrayDeque<>();
        System.out.println("enter number of searches: ");
        int n = sc.nextInt(); sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("enter search term: ");
            String term = sc.nextLine();
            if (searches.size() == 3) searches.pollFirst();
            searches.addLast(term);
        }
        System.out.println("last 3 searches: " + searches);
    }
}
