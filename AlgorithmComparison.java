package CodingPractice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AlgorithmComparison {

    public static List<String> getPredictionDiff(String predictions1, String predictions2) {
        Map<String, String> first = parse(predictions1);
        Map<String, String> second = parse(predictions2);
        List<String> result = new ArrayList<>();

        for (Map.Entry<String, String> entry : first.entrySet()) {
            String otherValue = second.get(entry.getKey());
            if (otherValue != null && !otherValue.equals(entry.getValue())) {
                result.add(entry.getKey());
            }
        }
        Collections.sort(result);
        return result;
    }

    private static Map<String, String> parse(String jsonLike) {
        Map<String, String> result = new HashMap<>();
        int index = 0;
        int[] end = new int[1];

        while (index < jsonLike.length()) {
            if (jsonLike.charAt(index) != '"') {
                index++;
                continue;
            }

            String key = readQuoted(jsonLike, index, end);
            index = end[0];
            while (index < jsonLike.length() && jsonLike.charAt(index) != ':') {
                index++;
            }
            index++; // Skip the colon.

            String value;
            if (index < jsonLike.length() && jsonLike.charAt(index) == '"') {
                value = readQuoted(jsonLike, index, end);
                index = end[0];
            } else {
                int valueEnd = index;
                while (valueEnd < jsonLike.length()
                        && jsonLike.charAt(valueEnd) != ','
                        && jsonLike.charAt(valueEnd) != '}') {
                    valueEnd++;
                }
                value = jsonLike.substring(index, valueEnd);
                index = valueEnd;
            }
            result.put(key, value);
        }
        return result;
    }

    private static String readQuoted(String text, int start, int[] end) {
        StringBuilder value = new StringBuilder();
        int index = start + 1;
        while (index < text.length()) {
            char current = text.charAt(index);
            if (current == '"') {
                end[0] = index + 1;
                return value.toString();
            }
            if (current == '\\' && index + 1 < text.length()) {
                value.append(current).append(text.charAt(index + 1));
                index += 2;
            } else {
                value.append(current);
                index++;
            }
        }
        end[0] = text.length();
        return value.toString();
    }

    public static void main(String[] args) {
        String first = "{\"hello\":\"world\",\"hi\":\"hello\",\"you\":\"me\"}";
        String second = "{\"hello\":\"world\",\"hi\":\"helloo\",\"you\":\"me\"}";
        System.out.println(getPredictionDiff(first, second)); // [hi]
    }
}
