package CodingPractice;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DistributedSystemRecovery {

    public static List<Integer> recoverNetwork(
            int networkNodes,
            List<Integer> networkFrom,
            List<Integer> networkTo,
            int company) {
        List<List<Integer>> adjacency = new ArrayList<>();
        for (int i = 0; i <= networkNodes; i++) {
            adjacency.add(new ArrayList<>());
        }
        for (int i = 0; i < networkFrom.size(); i++) {
            int from = networkFrom.get(i);
            int to = networkTo.get(i);
            adjacency.get(from).add(to);
            adjacency.get(to).add(from);
        }

        int[] distance = new int[networkNodes + 1];
        Arrays.fill(distance, -1);
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        distance[company] = 0;
        queue.add(company);
        int maxDistance = 0;

        while (!queue.isEmpty()) {
            int node = queue.remove();
            for (int neighbor : adjacency.get(node)) {
                if (distance[neighbor] == -1) {
                    distance[neighbor] = distance[node] + 1;
                    maxDistance = Math.max(maxDistance, distance[neighbor]);
                    queue.add(neighbor);
                }
            }
        }

        List<List<Integer>> buckets = new ArrayList<>();
        for (int d = 0; d <= maxDistance; d++) {
            buckets.add(new ArrayList<>());
        }
        for (int node = 1; node <= networkNodes; node++) {
            if (distance[node] > 0) {
                buckets.get(distance[node]).add(node);
            }
        }

        List<Integer> result = new ArrayList<>();
        for (int d = 1; d <= maxDistance; d++) {
            result.addAll(buckets.get(d));
        }
        return result;
    }

    public static void main(String[] args) {
        List<Integer> from = Arrays.asList(1, 2, 2);
        List<Integer> to = Arrays.asList(2, 3, 4);
        System.out.println(recoverNetwork(4, from, to, 1)); // [2, 3, 4]
    }
}
