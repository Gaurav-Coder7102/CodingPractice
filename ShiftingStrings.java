package CodingPractice;

public class ShiftingStrings {

    public static String shiftStrings(String s, int leftShifts, int rightShifts) {
        int length = s.length();
        int netLeftShifts = (int) ((((long) leftShifts - rightShifts) % length + length) % length);
        return s.substring(netLeftShifts) + s.substring(0, netLeftShifts);
    }

    public static void main(String[] args) {
        System.out.println(shiftStrings("abcdefg", 2, 4)); // fgabcde
    }
}
