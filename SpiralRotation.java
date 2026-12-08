package CodingPractice;

import java.util.ArrayList;
import java.util.List;

public class SpiralRotation {

    public static List<Integer> sprialRole(int[][] matrix) {
        List<Integer> result = new ArrayList<>();

        int top = 0;
        int bottom = matrix.length - 1;
        System.out.println("Bootom" + bottom);
        int left = 0;
        int right = matrix[0].length - 1;

        System.out.println("roight" + right);

        while (top <= bottom && left <= right) // this Boundries Condition
        {
            // Now We Have traverse From Left to Right

            for (int i = left; i <= right; i++) {
                result.add(matrix[top][i]);
            }

            top++;

            // Now We Have Traverse From top to Bottom

            for (int i = top; i <= bottom; i++) {
                result.add(matrix[i][right]);
            }

            right--;

            // Now we Have To Traverse from right to left
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    result.add(matrix[bottom][i]);
                }
                bottom--;
            }

            // Now we Have Traverse from bottom to top
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    result.add(matrix[i][left]);
                }
                left++;
            }

            

        }
        return result;

    }

    public static void main(String[] args) {
        int[][] matrix = {
                { 1, 2, 3 },
                { 4, 5, 6 },
                { 7, 8, 9 },
                { 3, 8, 9 }
        };

        System.out.println(sprialRole(matrix));

    }
}
