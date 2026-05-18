import java.util.*;

/**
 * ============================================================
 * HACKERRANK MOCK TEST — 75 MINUTES
 * ============================================================
 *
 * RULES:
 *   1. Start a timer for 75 minutes NOW.
 *   2. Do NOT look at Main.java or any reference solutions.
 *   3. Do NOT use the internet or AI for help.
 *   4. Implement the 3 methods below.
 *   5. Run this file to check your answers: javac src\MockTest.java && java -cp src MockTest
 *   6. When the timer runs out, STOP — even if you're not done.
 *   7. After you're done, tell me your results and I will review.
 *
 * SUGGESTED TIME BUDGET:
 *   - Problem 1 (Easy):    15 minutes
 *   - Problem 2 (Medium):  25 minutes
 *   - Problem 3 (Medium):  30 minutes
 *   - Buffer:               5 minutes
 *
 * GOOD LUCK!
 * ============================================================
 */
public class MockTest {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║     HACKERRANK MOCK TEST — 75 MIN       ║");
        System.out.println("║  3 Problems: 1 Easy + 2 Medium          ║");
        System.out.println("║  START YOUR TIMER NOW!                  ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println();

        int score = 0;
        int total = 0;

        System.out.println("─── Problem 1: Compress String (Easy) ───");
        score += runProblem1Checks();
        total += 5;
        System.out.println();

        System.out.println("─── Problem 2: Product of Array Except Self (Medium) ───");
        score += runProblem2Checks();
        total += 5;
        System.out.println();

        System.out.println("─── Problem 3: Minimum Window Substring (Medium) ───");
        score += runProblem3Checks();
        total += 5;
        System.out.println();

        System.out.println("══════════════════════════════════════════");
        System.out.printf("SCORE: %d / %d%n", score, total);
        if (score == total) {
            System.out.println("PERFECT! All problems solved correctly.");
        } else if (score >= 10) {
            System.out.println("GREAT — you'd likely pass a HackerRank screening.");
        } else if (score >= 5) {
            System.out.println("DECENT — keep practicing medium problems.");
        } else {
            System.out.println("NEEDS WORK — review the patterns from Days 1-5.");
        }
        System.out.println("══════════════════════════════════════════");
    }

    // ================================================================
    // PROBLEM 1 (Easy) — Compress String
    // ================================================================
    //
    // Given a string of characters, compress it by replacing consecutive
    // repeated characters with the character followed by the count.
    // If a character appears only once, just keep the character (no count).
    //
    // Examples:
    //   "aabcccccaaa" -> "a2bc5a3"
    //   "abcdef"      -> "abcdef"       (no repeats, no counts needed)
    //   "aaa"         -> "a3"
    //   ""            -> ""
    //   "a"           -> "a"
    //
    // Constraints:
    //   - Input contains only lowercase English letters
    //   - Return the compressed string
    //
    static String problem1_CompressString(String s) {
        if (s.isEmpty()) return "";

        StringBuilder sb = new StringBuilder();
        int count = 1;
        char last = s.charAt(0);
        for (int i = 1; i < s.length(); i++) {
            char c = s.charAt(i);
            if (last != c) {
                sb.append(last);
                if (count > 1) {
                    sb.append(count);
                }
                last = c;
                count = 1;
            } else {
                count++;
            }
        }
        sb.append(last);
        if (count > 1) {
            sb.append(count);
        }
        return sb.toString();
    }

    // ================================================================
    // PROBLEM 2 (Medium) — Product of Array Except Self
    // ================================================================
    //
    // Given an integer array nums, return an array where each element
    // at index i is the product of ALL elements EXCEPT nums[i].
    //
    // You must solve it WITHOUT using division.
    //
    // Examples:
    //   [1,2,3,4]   -> [24,12,8,6]
    //   [-1,1,0,-3] -> [0,0,3,0]
    //   [2,3]       -> [3,2]
    //
    // Constraints:
    //   - Do NOT use division
    //   - O(n) time expected
    //   - Array has at least 2 elements
    //
    static int[] problem2_ProductExceptSelf(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];

        // Pass 1: fill result[i] with product of everything LEFT of i
        result[0] = 1;                          // nothing to the left of index 0
        for (int i = 1; i < n; i++) {
            result[i] = result[i - 1] * nums[i - 1];
        }
        // result = [1, 1, 2, 6] for input [1,2,3,4]

        // Pass 2: multiply each result[i] by product of everything RIGHT of i
        int suffix = 1;                         // nothing to the right of last index
        for (int i = n - 1; i >= 0; i--) {
            result[i] = result[i] * suffix;
            suffix = suffix * nums[i];
        }
        // result = [24, 12, 8, 6] ✓

        return result;
    }

    // ================================================================
    // PROBLEM 3 (Medium) — Minimum Window Substring
    // ================================================================
    //
    // Given two strings s and t, return the smallest substring of s
    // that contains ALL characters of t (including duplicates).
    // If no such substring exists, return "".
    //
    // Examples:
    //   s="ADOBECODEBANC", t="ABC" -> "BANC"
    //   s="a", t="a"               -> "a"
    //   s="a", t="aa"              -> ""   (need 2 a's but only have 1)
    //   s="aa", t="aa"             -> "aa"
    //
    // Constraints:
    //   - Characters are case-sensitive
    //   - t may contain duplicate characters
    //   - Return "" if impossible
    //
    static String problem3_MinWindowSubstring(String s, String t) {
        if (s.length() < t.length()) return "";

        // Step 1: count characters we need from t
        HashMap<Character, Integer> need = new HashMap<>();
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            need.put(c, need.getOrDefault(c, 0) + 1);
        }

        // Step 2: sliding window
        HashMap<Character, Integer> have = new HashMap<>();
        int matched = 0;               // how many unique chars are fully matched
        int required = need.size();     // how many unique chars we need to match
        int bestLeft = 0, bestLen = Integer.MAX_VALUE;
        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            // Expand: add right char to window
            char c = s.charAt(right);
            have.put(c, have.getOrDefault(c, 0) + 1);

            // Check if this char is now fully matched
            if (need.containsKey(c) && have.get(c).intValue() == need.get(c).intValue()) {
                matched++;
            }

            // Contract: shrink from left while window is valid
            while (matched == required) {
                // Record if this is the best window so far
                int windowLen = right - left + 1;
                if (windowLen < bestLen) {
                    bestLen = windowLen;
                    bestLeft = left;
                }

                // Remove left char from window
                char leftChar = s.charAt(left);
                have.put(leftChar, have.get(leftChar) - 1);
                if (need.containsKey(leftChar) && have.get(leftChar) < need.get(leftChar)) {
                    matched--;
                }
                left++;
            }
        }

        return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestLeft, bestLeft + bestLen);
    }

    // ================================================================
    // TEST CHECKS — DO NOT MODIFY BELOW THIS LINE
    // ================================================================

    private static int runProblem1Checks() {
        String[][] tests = {
                {"aabcccccaaa", "a2bc5a3"},
                {"abcdef", "abcdef"},
                {"aaa", "a3"},
                {"", ""},
                {"a", "a"},
        };
        int passed = 0;
        for (String[] test : tests) {
            String got = problem1_CompressString(test[0]);
            boolean ok = test[1].equals(got);
            if (ok) passed++;
            String status = ok ? "OK" : "FAIL";
            System.out.printf("  input=\"%s\" -> got=\"%s\", expected=\"%s\" [%s]%n",
                    test[0], got, test[1], status);
        }
        System.out.printf("  Passed: %d/%d%n", passed, tests.length);
        return passed;
    }

    private static int runProblem2Checks() {
        int[][] inputs = {
                {1, 2, 3, 4},
                {-1, 1, 0, -3},
                {2, 3},
                {1, 1, 1, 1, 1},
                {2, 0, 0, 5},
        };
        int[][] expected = {
                {24, 12, 8, 6},
                {0, 0, 3, 0},
                {3, 2},
                {1, 1, 1, 1, 1},
                {0, 0, 0, 0},
        };
        int passed = 0;
        for (int i = 0; i < inputs.length; i++) {
            int[] got = problem2_ProductExceptSelf(inputs[i]);
            boolean ok = got != null && Arrays.equals(got, expected[i]);
            if (ok) passed++;
            String status = ok ? "OK" : "FAIL";
            System.out.printf("  input=%s -> got=%s, expected=%s [%s]%n",
                    Arrays.toString(inputs[i]),
                    got == null ? "null" : Arrays.toString(got),
                    Arrays.toString(expected[i]), status);
        }
        System.out.printf("  Passed: %d/%d%n", passed, inputs.length);
        return passed;
    }

    private static int runProblem3Checks() {
        String[][] tests = {
                {"ADOBECODEBANC", "ABC", "BANC"},
                {"a", "a", "a"},
                {"a", "aa", ""},
                {"aa", "aa", "aa"},
                {"cabwefgewcwaefgcf", "cae", "cwae"},
        };
        int passed = 0;
        for (String[] test : tests) {
            String got = problem3_MinWindowSubstring(test[0], test[1]);
            boolean ok = test[2].equals(got);
            if (ok) passed++;
            String status = ok ? "OK" : "FAIL";
            System.out.printf("  s=\"%s\", t=\"%s\" -> got=\"%s\", expected=\"%s\" [%s]%n",
                    test[0], test[1], got, test[2], status);
        }
        System.out.printf("  Passed: %d/%d%n", passed, tests.length);
        return passed;
    }
}

