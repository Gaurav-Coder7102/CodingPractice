package CodingPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class StreamingGroups {

    public static int findMaxWatchParties(
            List<Integer> engagementScores,
            int minWatchPartyScore) {
        List<Integer> sorted = new ArrayList<>(engagementScores);
        sorted.sort(Collections.reverseOrder());

        int parties = 0;
        int groupSize = 0;
        for (int score : sorted) {
            groupSize++;
            if ((long) groupSize * score >= minWatchPartyScore) {
                parties++;
                groupSize = 0;
            }
        }
        return parties;
    }

    public static void main(String[] args) {
        System.out.println(findMaxWatchParties(Arrays.asList(3, 4, 5), 5)); // 2
    }
}
