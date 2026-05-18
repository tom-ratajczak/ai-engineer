import java.util.*;

public class AlgorithmPractice {

    // ─────────────────────────────────────────────────────────────────────────
    // Task 1: Minimum Meeting Rooms
    //
    // Given a list of meeting intervals [start, end], return the minimum number
    // of conference rooms required so no two overlapping meetings share a room.
    //
    // Example: [[0,30],[5,10],[15,20]] -> 2
    // Example: [[7,10],[2,4]]          -> 1
    //
    // Current approach: O(n²) — for every meeting, counts how many others are
    // running at the same time by scanning the full list.
    //
    // Improvement opportunity: sort start/end times separately and use a
    // two-pointer sweep, or sort by start and use a min-heap tracking end times
    // — both run in O(n log n) with O(n) space.
    // ─────────────────────────────────────────────────────────────────────────
    static int minMeetingRooms(int[][] intervals) {
        if (intervals == null || intervals.length == 0) return 0;

        int maxRooms = 0;

        for (int i = 0; i < intervals.length; i++) {
            int roomsNeeded = 1;

            for (int j = 0; j < intervals.length; j++) {
                if (i == j) continue;
                int startI = intervals[i][0], endI = intervals[i][1];
                int startJ = intervals[j][0], endJ = intervals[j][1];
                // count every meeting that overlaps with meeting i
                if (startJ < endI && endJ > startI) {
                    roomsNeeded++;
                }
            }

            maxRooms = Math.max(maxRooms, roomsNeeded);
        }

        return maxRooms;
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Task 2: Longest Common Subsequence (LCS)
    //
    // Given two strings, return the length of their longest common subsequence.
    // A subsequence keeps relative order but elements need not be adjacent.
    //
    // Example: "abcde", "ace"   -> 3  ("ace")
    // Example: "abc",   "abc"   -> 3
    // Example: "abc",   "def"   -> 0
    //
    // Current approach: plain recursion — O(2^(m+n)) because every branch
    // recomputes the same overlapping sub-problems from scratch.
    //
    // Improvement opportunity: add a memo table (top-down) or convert to a
    // bottom-up 2-D DP table — both reduce to O(m * n) time and space.
    // ─────────────────────────────────────────────────────────────────────────
    static int longestCommonSubsequence(String a, String b) {
        return lcsRecurse(a, b, a.length(), b.length());
    }

    private static int lcsRecurse(String a, String b, int m, int n) {
        if (m == 0 || n == 0) return 0;

        if (a.charAt(m - 1) == b.charAt(n - 1)) {
            return 1 + lcsRecurse(a, b, m - 1, n - 1);
        }

        int skipA = lcsRecurse(a, b, m - 1, n);
        int skipB = lcsRecurse(a, b, m, n - 1);
        return Math.max(skipA, skipB);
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
        String[][] pairs   = {{"abcde","ace"}, {"abc","abc"}, {"abc","def"}, {"","abc"}, {"oxcpqrsvwf","shmtulqrypy"}};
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