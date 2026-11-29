package CodingPractice;

import java.util.*;

public class ConsignmentShipping {

    public static long getMinimumOperations(List<Integer> quantity) {

        int n = quantity.size();
        long total = 0;


        
        // Calculate total quantity
        for (int q : quantity) {
            total += q;
        }

        long prefix = 0;
        long best = Long.MAX_VALUE;

        // Check all valid split positions (1 to n-1)
        int i = 0;

        for (int q : quantity) {

            // Last element cannot be a split point
            if (i == n - 1) {
                break;
            }

            prefix += q;

            // Calculate difference between both consignments
            long diff = Math.abs(2 * prefix - total);

            if (diff < best) {
                best = diff;
            }

            i++;
        }

        return best;
    }

    public static void main(String[] args) {

        // Sample input
        List<Integer> quantity = Arrays.asList(1, 4, 4,5);

        // Call method
        long result = getMinimumOperations(quantity);

        // Print output
        System.out.println("Minimum Operations: " + result);
    }
}
