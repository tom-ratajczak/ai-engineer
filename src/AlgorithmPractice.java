import java.util.*;

public class AlgorithmPractice {

    // Task 1: Minimum Meeting Rooms
    // Given a list of meeting intervals [start, end], return the minimum number
    // of conference rooms required so no two overlapping meetings share a room.
    //
    // Example: [[0,30],[5,10],[15,20]] -> 2
    // Example: [[7,10],[2,4]]          -> 1
    //
    // Approach: sort by start time, use a min-heap of end times.
    // A room is reused when the earliest-ending meeting finishes before the next starts.
    // O(n log n) time, O(n) space.
    static int minMeetingRooms(int[][] intervals) {
        if (intervals.length == 0) return 0;

        // sort meetings by start time — NOTE: subtraction comparator risks overflow
        // for large negative values; Integer.compare should be used instead
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        // min-heap of end times: top is the room that frees up soonest
        PriorityQueue<Integer> endTimes = new PriorityQueue<>();
        endTimes.offer(intervals[0][1]);

        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] >= endTimes.peek()) {
                endTimes.poll();
            }
            endTimes.offer(intervals[i][1]);
        }

        return endTimes.size();
    }

    // Task 2: Longest Common Subsequence (LCS)
    // Given two strings, return the length of their longest common subsequence.
    //
    // Example: "abcde", "ace"  -> 3
    // Example: "abc",   "abc"  -> 3
    // Example: "abc",   "def"  -> 0
    //
    // Approach: bottom-up 2D DP table.
    // dp[i][j] = LCS length for a[0..i-1] and b[0..j-1].
    // O(m * n) time and space.
    static int longestCommonSubsequence(String a, String b) {
        int m = a.length();
        int n = b.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (a.charAt(i - 1) == b.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        return dp[m][n];
    }

    // dead code — no longer called after switching to DP above
    private static int lcsRecurse(String a, String b, int m, int n) {
        if (m == 0 || n == 0) return 0;
        if (a.charAt(m - 1) == b.charAt(n - 1)) {
            return 1 + lcsRecurse(a, b, m - 1, n - 1);
        }
        return Math.max(lcsRecurse(a, b, m - 1, n), lcsRecurse(a, b, m, n - 1));
    }

    // ── check runners ─────────────────────────────────────────────────────────

    public static void main(String[] args) {
        runTask1Checks();
        System.out.println();
        runTask2Checks();
    }

    private static void runTask1Checks() {
        System.out.println("Task 1 checks (minMeetingRooms):");
        int[][][] tests = {
            {{0, 30}, {5, 10}, {15, 20}},
            {{7, 10}, {2, 4}},
            {{1, 5}, {2, 6}, {3, 7}, {4, 8}},
            {{1, 10}},
            {{1, 4}, {4, 5}},
        };
        int[] expected = {2, 1, 4, 1, 1};
        for (int i = 0; i < tests.length; i++) {
            int got = minMeetingRooms(tests[i]);
            System.out.printf("  %s -> got=%d expected=%d [%s]%n",
                format(tests[i]), got, expected[i], got == expected[i] ? "OK" : "FAIL");
        }
    }

    private static void runTask2Checks() {
        System.out.println("Task 2 checks (longestCommonSubsequence):");
        String[][] pairs    = {{"abcde","ace"}, {"abc","abc"}, {"abc","def"}, {"","abc"}, {"oxcpqrsvwf","shmtulqrypy"}};
        int[]      expected = {3, 3, 0, 0, 2};
        for (int i = 0; i < pairs.length; i++) {
            int got = longestCommonSubsequence(pairs[i][0], pairs[i][1]);
            System.out.printf("  (\"%s\", \"%s\") -> got=%d expected=%d [%s]%n",
                pairs[i][0], pairs[i][1], got, expected[i], got == expected[i] ? "OK" : "FAIL");
        }
    }

    private static String format(int[][] intervals) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < intervals.length; i++) {
            if (i > 0) sb.append(", ");
            sb.append(Arrays.toString(intervals[i]));
        }
        return sb.append("]").toString();
    }
}