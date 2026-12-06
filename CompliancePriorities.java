package CodingPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

public class CompliancePriorities {

    public static List<Integer> reassignedPriorities(List<Integer> priorities) {
        TreeSet<Integer> sorted = new TreeSet<>(priorities);
        Map<Integer, Integer> rank = new HashMap<>();
        int nextRank = 1;
        for (int value : sorted) {
            rank.put(value, nextRank++);
        }

        List<Integer> result = new ArrayList<>(priorities.size());
        for (int priority : priorities) {
            result.add(rank.get(priority));
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(reassignedPriorities(Arrays.asList(1, 4, 8, 4)));
        // [1, 2, 3, 2]
    }
}
