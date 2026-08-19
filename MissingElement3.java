import java.util.*;
public class MissingElement3 {
    static int missingElement3(int a[], int n) {
        boolean h[] = new boolean[n + 1];
        for(int i = 0; i < n - 1; i++) {
            h[a[i]]=true;;
        }
        for(int i = 1; i <= n; i++) {
            if(h[i] == false)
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
        int result = missingElement3(a, n);
        System.out.println("Missing element: " + result);
    }
}