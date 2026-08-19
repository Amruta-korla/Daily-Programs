import java.util.*;
public class MissingElement2 {
    static int missingElement2(int a[], int n) {
        int h[] = new int[n + 1];
        for(int i = 0; i < n - 1; i++) {
            h[a[i]]++;
        }
        for(int i = 1; i <= n; i++) {
            if(h[i] == 0)
                return i;
        }
        return -1;
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n:");
        int n = sc.nextInt();
        int a[] = new int[n - 1];
        System.out.println("Enter array elements:");
        for(int i = 0; i < n - 1; i++)
            a[i] = sc.nextInt();
        int result = missingElement2(a, n);
        System.out.println("Missing element: " + result);
    }
}