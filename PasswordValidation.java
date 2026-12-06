package CodingPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PasswordValidation {

    public static List<String> getPasswordStrength(
            List<String> passwords,
            List<String> commonWords) {
        Set<String> common = new HashSet<>(commonWords);
        List<String> result = new ArrayList<>(passwords.size());

        for (String password : passwords) {
            boolean weak = password.length() < 6
                    || password.chars().allMatch(Character::isDigit)
                    || password.chars().allMatch(c -> c >= 'a' && c <= 'z')
                    || password.chars().allMatch(c -> c >= 'A' && c <= 'Z');

            for (int start = 0; start < password.length() && !weak; start++) {
                for (int end = start + 1; end <= password.length(); end++) {
                    if (common.contains(password.substring(start, end))) {
                        weak = true;
                        break;
                    }
                }
            }
            result.add(weak ? "weak" : "strong");
        }
        return result;
    }

    public static void main(String[] args) {
        List<String> passwords = Arrays.asList(
                "iliketoCoDe", "teaMAKEsmehappy", "123456789", "xYz12", "password");
        List<String> commonWords = Arrays.asList("coffee", "code", "happy");
        System.out.println(getPasswordStrength(passwords, commonWords));
        // [strong, weak, weak, weak, weak]
    }
}
