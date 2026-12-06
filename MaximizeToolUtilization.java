package CodingPractice;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

public class MaximizeToolUtilization {

    public static long maximizeToolValue(List<Integer> remainingUses, int m) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int uses : remainingUses) {
            if (uses > 0) {
                maxHeap.offer(uses);
            }
        }

        long total = 0;
        while (m-- > 0 && !maxHeap.isEmpty()) {
            int uses = maxHeap.poll();
            total += uses;
            if (uses > 1) {
                maxHeap.offer(uses - 1);
            }
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println(maximizeToolValue(Arrays.asList(1, 2, 4), 4)); // 11
    }
}
