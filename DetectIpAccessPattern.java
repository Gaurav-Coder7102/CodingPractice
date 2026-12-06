package CodingPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DetectIpAccessPattern {

    public static List<Integer> getSpammerIPs(
            List<Integer> ip,
            List<Integer> timestamp,
            int k,
            int t) {
        Map<Integer, List<Integer>> timestampsByIp = new HashMap<>();
        for (int i = 0; i < ip.size(); i++) {
            timestampsByIp.computeIfAbsent(ip.get(i), ignored -> new ArrayList<>())
                    .add(timestamp.get(i));
        }

        List<Integer> spammers = new ArrayList<>();
        for (Map.Entry<Integer, List<Integer>> entry : timestampsByIp.entrySet()) {
            List<Integer> times = entry.getValue();
            if (times.size() <= k) {
                continue;
            }
            Collections.sort(times);
            int left = 0;
            for (int right = 0; right < times.size(); right++) {
                while ((long) times.get(right) - times.get(left) >= t) {
                    left++;
                }
                if (right - left + 1 > k) {
                    spammers.add(entry.getKey());
                    break;
                }
            }
        }

        Collections.sort(spammers);
        return spammers;
    }

    public static void main(String[] args) {
        List<Integer> ips = Arrays.asList(1, 2, 1);
        List<Integer> timestamps = Arrays.asList(6, 10, 15);
        System.out.println(getSpammerIPs(ips, timestamps, 1, 10)); // [1]
    }
}
