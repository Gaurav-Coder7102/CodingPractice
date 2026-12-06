package CodingPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArraySplit {

    public static int getMaxSum(List<Integer> arr) {
        int n = arr.size();
        int[] values = new int[n];
        int maxValue = 0;
        for (int i = 0; i < n; i++) {
            values[i] = arr.get(i);
            maxValue = Math.max(maxValue, values[i]);
        }

        int[] suffixDistinct = new int[n + 1];
        boolean[] seen = new boolean[maxValue + 1];
        int distinctCount = 0;
        for (int i = n - 1; i >= 0; i--) {
            if (!seen[values[i]]) {
                seen[values[i]] = true;
                distinctCount++;
            }
            suffixDistinct[i] = distinctCount;
        }

        seen = new boolean[maxValue + 1];
        distinctCount = 0;
        int best = 0;
        for (int split = 1; split < n; split++) {
            int value = values[split - 1];
            if (!seen[value]) {
                seen[value] = true;
                distinctCount++;
            }
            best = Math.max(best, distinctCount + suffixDistinct[split]);
        }
        return best;
    }

    public static void main(String[] args) {
        List<Integer> values = new ArrayList<>(Arrays.asList(3, 1, 4, 1, 5));
        System.out.println(getMaxSum(values)); // 5
    }
}
