package CodingPractice;

public class CircularNetwork {

    public static int getMinimumMoves(String components) {
        if (components == null || components.isEmpty()) {
            return 0;
        }

        String s = components.trim();
        int n = s.length();
        int computerCount = 0;
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == 'C') {
                computerCount++;
            }
        }
        if (computerCount == 0 || computerCount == n) {
            return 0;
        }

        int networkCount = 0;
        for (int i = 0; i < computerCount; i++) {
            if (s.charAt(i) == 'N') {
                networkCount++;
            }
        }

        int minimum = networkCount;
        for (int start = 1; start < n; start++) {
            if (s.charAt(start - 1) == 'N') {
                networkCount--;
            }
            if (s.charAt((start + computerCount - 1) % n) == 'N') {
                networkCount++;
            }
            minimum = Math.min(minimum, networkCount);
        }
        return minimum;
    }

    public static void main(String[] args) {
        System.out.println(getMinimumMoves("CNCN")); // 1
    }
}
