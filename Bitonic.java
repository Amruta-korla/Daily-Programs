import java.util.*;
class Bitonic {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a[] = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int phase = 0; 
        boolean perfect = true;
        for (int i = 1; i < n; i++) {
            if (a[i] > a[i - 1]) {
                if (phase != 0) {
                    perfect = false;
                    break;
                }
            }
            else if (a[i] == a[i - 1]) {
                if (phase == 2) {
                    perfect = false;
                    break;
                }
                phase = 1;
            }
            else {
                phase = 2;
            }
        }
        System.out.println(perfect);
    }
}
