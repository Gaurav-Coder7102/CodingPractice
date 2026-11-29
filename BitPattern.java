import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

class BitPattern {
  

public static List<String> bitPattern(List<Integer> num) {

    List<String> result = new ArrayList<>();

    if (num == null || num.isEmpty()) {
        result.add("");
        result.add("");
        return result;
    }

    Map<Integer, Integer> futureCount = new HashMap<>();

    // Count frequency of all elements
    for (Integer value : num) {
        futureCount.put(
            value,
            futureCount.getOrDefault(value, 0) + 1
        );
    }

    Set<Integer> seen = new HashSet<>();

    StringBuilder string1 = new StringBuilder();
    StringBuilder string2 = new StringBuilder();

    for (Integer value : num) {

        // Remove current occurrence from future
        futureCount.put(value, futureCount.get(value) - 1);

        // string1 => appeared before
        string1.append(seen.contains(value) ? '1' : '0');

        // string2 => appears later
        string2.append(futureCount.get(value) > 0 ? '1' : '0');

        // Mark as seen
        seen.add(value);
    }

    result.add(string1.toString());
    result.add(string2.toString());

    return result;
}


public static void main(String[] args) {
    List<Integer> num = List.of(1, 2, 1, 3, 2);
    List<String> result = bitPattern(num);
    System.out.println(result); // Output: [00101, 11000]

}
}