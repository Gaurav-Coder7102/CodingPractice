package CodingPractice;

import java.util.Arrays;
import java.util.List;

public class MaximizeArraySum {

    public static long getMaxSum(List<Integer> arr) {
        int n = arr.size();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) {
            values[i] = arr.get(i);
        }
        if (n <= 2) {
            long sum = 0;
            for (int value : values) {
                sum += value;
            }
            return sum;
        }

        int[] suffixMax = new int[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            suffixMax[i] = Math.max(suffixMax[i + 1], values[i]);
        }

        long sum = (long) values[0] + values[n - 1];
        int prefixMax = values[0];
        for (int i = 1; i < n - 1; i++) {
            int cap = Math.min(prefixMax, suffixMax[i + 1]);
            sum += Math.max(values[i], cap);
            prefixMax = Math.max(prefixMax, values[i]);
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println(getMaxSum(Arrays.asList(5, 1, 7, 1, 4))); // 25
    }
}
