package CodingPractice;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class MinimizeDecompressionSteps {

    public static int minimizeDecompressionSteps(List<Integer> ids) {
        Set<Integer> evenValues = new HashSet<>();
        for (int id : ids) {
            int value = id;
            while (value % 2 == 0) {
                if (!evenValues.add(value)) {
                    break;
                }
                value /= 2;
            }
        }
        return evenValues.size();
    }

    public static void main(String[] args) {
        System.out.println(minimizeDecompressionSteps(Arrays.asList(4, 2, 4, 3, 6, 12)));
        // 4
    }
}
