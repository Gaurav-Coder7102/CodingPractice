package CodingPractice;

import java.util.Arrays;
import java.util.List;

public class OptimizingServers {

    public static int optimizeServers(List<Integer> power, List<Integer> cost) {
        int n = power.size();
        int[] powers = new int[n];
        int[] costs = new int[n];
        Integer[] indices = new Integer[n];
        for (int i = 0; i < n; i++) {
            powers[i] = power.get(i);
            costs[i] = cost.get(i);
            indices[i] = i;
        }
        Arrays.sort(indices, (a, b) -> Integer.compare(powers[b], powers[a]));

        int remaining = 0;
        int minCostOfStrongerServer = Integer.MAX_VALUE;
        int i = 0;
        while (i < n) {
            int j = i;
            int groupMinCost = Integer.MAX_VALUE;
            while (j < n && powers[indices[j]] == powers[indices[i]]) {
                int server = indices[j];
                if (costs[server] <= minCostOfStrongerServer) {
                    remaining++;
                }
                groupMinCost = Math.min(groupMinCost, costs[server]);
                j++;
            }
            minCostOfStrongerServer = Math.min(minCostOfStrongerServer, groupMinCost);
            i = j;
        }
        return remaining;
    }

    public static void main(String[] args) {
        System.out.println(optimizeServers(
                Arrays.asList(1, 4, 6, 3), Arrays.asList(1, 2, 4, 3))); // 3
    }
}
