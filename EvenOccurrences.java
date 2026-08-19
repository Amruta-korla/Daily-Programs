import java.util.*;
class EvenOccurrences {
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
        ArrayList<Integer> result = new ArrayList<>();
        for (int x : hm.keySet()) {
            if (hm.get(x) % 2 == 0) {
                result.add(x);
            }
        }
        if (result.isEmpty())
            result.add(-1);
        System.out.println(result);
    }
}
