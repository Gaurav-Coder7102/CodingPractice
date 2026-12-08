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






    public static long minCode(
            List<Integer> batchSize,
            List<Integer> processingTime,
            List<Integer> numTasks) {

            Long maxTime=0l;
            for (int i=0;i<batchSize.size();i++)
            {
                long batches=numTasks.get(i)+batchSize.get(i)-1;
                 System.out.println("batches before division: "+batches);

                batches/=batchSize.get(i);

                System.out.println("batches after division: "+batches);

                long time=batches*processingTime.get(i);
                System.out.println("time for task "+i+": "+time);

                maxTime=Math.max(maxTime,time);
                System.out.println("maxTime after task "+i+": "+maxTime);
            }
          return maxTime;

            }


    public static void main(String[] args) {
        System.out.println(minCode(
                Arrays.asList(4, 3), Arrays.asList(6, 5), Arrays.asList(8, 8)));
        // 15
    }
}

