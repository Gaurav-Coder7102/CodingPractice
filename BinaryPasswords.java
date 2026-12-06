package CodingPractice;

public class BinaryPasswords {

    public static String getMaximumXor(String s, String t) {
        int ones = 0;
        for (int i = 0; i < t.length(); i++) {
            if (t.charAt(i) == '1') {
                ones++;
            }
        }
        int zeros = t.length() - ones;
        StringBuilder result = new StringBuilder(s.length());

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '0') {
                if (ones > 0) {
                    ones--;
                    result.append('1');
                } else {
                    zeros--;
                    result.append('0');
                }
            } else if (zeros > 0) {
                zeros--;
                result.append('1');
            } else {
                ones--;
                result.append('0');
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(getMaximumXor("0011110", "1111000")); // 1111101
    }
}
