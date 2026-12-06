package CodingPractice;

import java.util.Arrays;
import java.util.List;

public class TaskQueue {

    public static long minTime(
            List<Integer> batchSize,
            List<Integer> processingTime,
            List<Integer> numTasks) {
        long answer = 0;
        for (int i = 0; i < batchSize.size(); i++) {
            long batches = ((long) numTasks.get(i) + batchSize.get(i) - 1)
                    / batchSize.get(i);
            answer = Math.max(answer, batches * processingTime.get(i));
        }
        return answer;
    }

    public static void main(String[] args) {
        System.out.println(minTime(
                Arrays.asList(4, 3), Arrays.asList(6, 5), Arrays.asList(8, 8)));
        // 15
    }
}
