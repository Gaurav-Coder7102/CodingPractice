package CodingPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EqualDistance {

    public static List<Long> countMinimumOperations(
            List<Integer> distance,
            List<Integer> targetDistance) {
        int n = distance.size();
        long[] sorted = new long[n];
        for (int i = 0; i < n; i++) {
            sorted[i] = distance.get(i);
        }
        Arrays.sort(sorted);

        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + sorted[i];
        }

        List<Long> result = new ArrayList<>(targetDistance.size());
        for (int target : targetDistance) {
            int low = 0;
            int high = n;
            while (low < high) {
                int middle = (low + high) >>> 1;
                if (sorted[middle] < target) {
                    low = middle + 1;
                } else {
                    high = middle;
                }
            }
            int belowTarget = low;
            long raise = (long) target * belowTarget - prefix[belowTarget];
            long lower = (prefix[n] - prefix[belowTarget])
                    - (long) target * (n - belowTarget);
            result.add(raise + lower);
        }
        return result;
    }

    public static void main(String[] args) {
        List<Integer> distances = Arrays.asList(50, 55, 60);
        List<Integer> targets = Arrays.asList(60, 55, 50, 65);
        System.out.println(countMinimumOperations(distances, targets));
        // [15, 10, 15, 30]
    }
}
