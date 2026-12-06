package CodingPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ClosestApiLatencySpikes {

    public static List<List<Integer>> closestLatencies(List<Integer> latencies) {
        int[] values = new int[latencies.size()];
        for (int i = 0; i < latencies.size(); i++) {
            values[i] = latencies.get(i);
        }
        Arrays.sort(values);

        int minDifference = Integer.MAX_VALUE;
        for (int i = 1; i < values.length; i++) {
            minDifference = Math.min(minDifference, values[i] - values[i - 1]);
        }

        List<List<Integer>> result = new ArrayList<>();
        for (int i = 1; i < values.length; i++) {
            if (values[i] - values[i - 1] == minDifference) {
                result.add(Arrays.asList(values[i - 1], values[i]));
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(closestLatencies(Arrays.asList(6, 2, 4, 10)));
        // [[2, 4], [4, 6]]
    }
}
