import java.util.*;
public class MissingDuplicate {
    static void findMissingAndDuplicate(int a[], int n) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            map.put(a[i], map.getOrDefault(a[i], 0) + 1);
        }
        int duplicate = -1;
        int missing = -1;
        for (int i = 1; i <= n; i++) {
            if (map.getOrDefault(i, 0) == 2)
                duplicate = i;
            if (!map.containsKey(i))
                missing = i;
        }
        System.out.println("[" + duplicate + " " + missing + "]");
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n:");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        findMissingAndDuplicate(a, n);
    }
}