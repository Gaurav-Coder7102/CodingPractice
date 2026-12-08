package CodingPractice;

import java.util.*;

public class FindDuplicate {
//Done
    public boolean containsDuplicate(int[] nums) {

        Set<Integer> set = new HashSet<>();

        for (int num : nums) {

            // add() returns false if element already exists
            if (!set.add(num)) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 1};
        System.out.println(new FindDuplicate().containsDuplicate(numbers)); // true
    }
}
