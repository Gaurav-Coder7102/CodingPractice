package CodingPractice;

import java.util.*;

class Solution {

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
}
