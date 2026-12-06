package CodingPractice;

import java.util.Arrays;
import java.util.List;

public class MinimumMoves {

    public static int minimumMoves(List<Integer> arr1, List<Integer> arr2) {
        long total = 0;
        for (int i = 0; i < arr1.size(); i++) {
            int first = arr1.get(i);
            int second = arr2.get(i);
            while (first > 0 || second > 0) {
                total += Math.abs(first % 10 - second % 10);
                first /= 10;
                second /= 10;
            }
        }
        return (int) total;
    }

    public static void main(String[] args) {
        System.out.println(minimumMoves(Arrays.asList(123, 543), Arrays.asList(321, 279)));
        // 16
    }
}
