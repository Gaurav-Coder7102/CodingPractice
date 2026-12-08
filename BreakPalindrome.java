package CodingPractice;

public class BreakPalindrome {

    public static String breakPalindrome(String palindromeStr) {
        char[] chars = palindromeStr.toCharArray();
        for (int i = 0; i < chars.length / 2; i++) {
            if (chars[i] != 'a') {
                chars[i] = 'a';
                return new String(chars);
            }
        }
        return "IMPOSSIBLE";
    }
//ddsd
    public static void main(String[] args) {
        System.out.println(breakPalindrome("aaabbaaa")); // aaaabaaa
    }
}
