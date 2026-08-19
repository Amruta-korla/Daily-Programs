import java.util.*;
public class MinheapString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PriorityQueue<String> pq = new PriorityQueue<>();
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            pq.add(sc.next());
        }
        while (!pq.isEmpty()) {
            System.out.println(pq.poll());
        }
    }
}
