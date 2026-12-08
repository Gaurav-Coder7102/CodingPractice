package CodingPractice;

import java.util.Arrays;

public class CompareStrings {

    public static String compareStrings(String firstString, String secondString, String thirdString) {
        String[] values = {firstString, secondString, thirdString};
        Arrays.sort(values);
        return values[0] + values[1] + values[2];
    }

//hhhh  
  public static void main(String[] args) {
        System.out.println(compareStrings("one", "two", "three")); // onethreetwo
    }
}
