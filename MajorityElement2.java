import java.util.*;
class MajorityElement2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a[] = new int[n];
        HashMap<Integer, Integer> hm = new HashMap<>();
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            if (hm.containsKey(a[i]))
                hm.put(a[i], hm.get(a[i]) + 1);
            else
                hm.put(a[i], 1);
        }
        for (int i = 0; i < n; i++) {
            if (hm.get(a[i]) > n / 3) {
                System.out.println(a[i]);
                return;
            }
        }
        System.out.println(-1);
    }
}
