import java.util.*;
class MeanofRange {
    public static int[] rangeMean(int[] arr, int[][] queries) {
        int n = arr.length;
        long[] prefix = new long[n];
        prefix[0] = arr[0];
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }
        int[] result = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int l = queries[i][0];
            int r = queries[i][1];
            long sum;
            if (l == 0) {
                sum = prefix[r];
            } else {
                sum = prefix[r] - prefix[l - 1];
            }
            int length = r - l + 1;
            result[i] = (int)(sum / length);
        }
        return result;
    }
    public static void main(String[] args) {
        int[] arr = {3, 7, 2, 8, 2};
        int[][] queries = {
            {0, 1},
            {1, 3},
            {2, 4}
        };
        int[] result = rangeMean(arr, queries);
        System.out.println(Arrays.toString(result));
    }
}
