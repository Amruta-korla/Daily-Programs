import java.util.*;
class MajorityElement1 {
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
        boolean found = false;
        Set<Integer> s = hm.keySet();
        for (int x : s) {
            if (hm.get(x) > n / 2) {
                System.out.println(x);
                found = true;
                break;
            }
        }
        if (!found)
            System.out.println(-1);
    }
}
   