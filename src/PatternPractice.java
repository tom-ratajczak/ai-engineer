import java.util.*;

/**
 * ============================================================
 * PATTERN PRACTICE: Prefix/Suffix + Sliding Window
 * ============================================================
 * These are the two patterns from mock test Problems 2 & 3.
 * 6 tasks total: 3 prefix/suffix, 3 sliding window.
 * Difficulty increases within each group.
 * ============================================================
 */
public class PatternPractice {

    public static void main(String[] args) {
        System.out.println("═══════════════════════════════════════════");
        System.out.println("  PATTERN PRACTICE: Prefix/Suffix + Sliding Window");
        System.out.println("═══════════════════════════════════════════");
        System.out.println();

        System.out.println("─── PREFIX / SUFFIX PATTERN ───");
        System.out.println();
        runP1Checks();
        System.out.println();
        runP2Checks();
        System.out.println();
        runP3Checks();
        System.out.println();

        System.out.println("─── SLIDING WINDOW PATTERN ───");
        System.out.println();
        runS1Checks();
        System.out.println();
        runS2Checks();
        System.out.println();
        runS3Checks();
    }

    // ================================================================
    // PREFIX/SUFFIX TASK 1 (Easy-Medium): Running Sum of Array
    // ================================================================
    // Given an array nums, return a new array where result[i] = sum of nums[0..i].
    //
    // Example: [1,2,3,4] -> [1,3,6,10]
    // Example: [1,1,1,1,1] -> [1,2,3,4,5]
    // Example: [3,1,2,10,1] -> [3,4,6,16,17]
    //
    // This is the simplest prefix pattern — just prefix sums.
    // Complexity: O(n) time, O(n) space (for the result array).
    //
    static int[] p1_RunningSum(int[] nums) {
        int [] results = new int[nums.length];
        results[0] = nums[0];
        for (int i = 1; i < nums.length; i++) {
            results[i] = results[i - 1] + nums[i];
        }
        return results;
    }

    // ================================================================
    // PREFIX/SUFFIX TASK 2 (Medium): Left and Right Sum Differences
    // ================================================================
    // Given an array nums of length n, return an array where:
    //   result[i] = |leftSum[i] - rightSum[i]|
    //
    // leftSum[i]  = sum of elements to the LEFT of index i  (0 if none)
    // rightSum[i] = sum of elements to the RIGHT of index i (0 if none)
    //
    // Example: [10,4,8,3] -> [15,1,11,22]
    //   leftSum  = [0, 10, 14, 22]
    //   rightSum = [15, 11, 3, 0]
    //   result   = [|0-15|, |10-11|, |14-3|, |22-0|] = [15, 1, 11, 22]
    //
    // Hint: build prefix sums from left, then suffix sums from right.
    // Complexity: O(n) time, O(n) space.
    //
    static int[] p2_LeftRightSumDifference(int[] nums) {
        int [] leftSum = new int[nums.length];
        int [] rightSum = new int[nums.length];

        if (nums.length <= 1) {
            return new int[] { 0 };
        }
        leftSum[0] = 0;
        for (int i = 1; i < nums.length; i++) {
            leftSum[i] = leftSum[i - 1] + nums[i - 1];
        }

        rightSum[nums.length - 1] = 0;
        for (int i = nums.length - 2; i >= 0; i--) {
            rightSum[i] = rightSum[i + 1] + nums[i + 1];
        }
        int [] result = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            result[i] = Math.abs(leftSum[i] - rightSum[i]);
        }
        return result;
    }

    // ================================================================
    // PREFIX/SUFFIX TASK 3 (Medium): Trapping Rain Water
    // ================================================================
    // Given an array of non-negative integers representing an elevation map
    // where each bar has width 1, compute how much water it can trap after rain.
    //
    // Example: [0,1,0,2,1,0,1,3,2,1,2,1] -> 6
    //
    //   Visual:
    //          #
    //      # ~ ~ # #
    //    # ~ # # # # # ~  #
    //   ─────────────────────
    //   0 1 0 2 1 0 1 3 2 1 2 1
    //
    // For each position i, water trapped = min(maxLeft, maxRight) - height[i]
    //
    // Hint: Use prefix max from left and suffix max from right.
    //   maxLeft[i]  = max of height[0..i]
    //   maxRight[i] = max of height[i..n-1]
    //   water at i  = min(maxLeft[i], maxRight[i]) - height[i]
    //
    // Complexity: O(n) time, O(n) space.
    //
    static int p3_TrappingRainWater(int[] height) {
        if (height == null || height.length <= 2) return 0;

        int [] maxLeft = new int[height.length];
        int [] maxRight = new int[height.length];

        maxLeft[0] = height[0];
        for (int i = 1; i < height.length; i++) {
            maxLeft[i] = Math.max(maxLeft[i - 1], height[i]);
        }

        maxRight[height.length - 1] = height[height.length - 1];
        for (int i = height.length - 2; i >= 0; i--) {
            maxRight[i] = Math.max(maxRight[i + 1], height[i]);
        }

        int sum = 0;
        for (int i = 0; i < height.length; i++) {
            sum += Math.min(maxLeft[i], maxRight[i]) - height[i];
        }
        return sum;
    }

    // ================================================================
    // SLIDING WINDOW TASK 1 (Easy-Medium): Max Sum of Subarray of Size K
    // ================================================================
    // Given an array and an integer k, return the maximum sum of any
    // contiguous subarray of exactly size k.
    //
    // Example: nums=[2,1,5,1,3,2], k=3 -> 9  (subarray [5,1,3])
    // Example: nums=[2,3,4,1,5], k=2 -> 7  (subarray [2,5]... wait, [3,4]=7)
    //
    // Hint: Fixed-size sliding window.
    //   1. Compute sum of first k elements
    //   2. Slide: add next element, remove leftmost element
    //   3. Track max sum
    //
    // Complexity: O(n) time, O(1) space.
    //
    static int s1_MaxSumSubarrayOfSizeK(int[] nums, int k) {
        // Step 1: sum the first window of size k
        int windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }
        int maxSum = windowSum;

        // Step 2: slide the window — add right, remove left
        for (int i = k; i < nums.length; i++) {
            windowSum += nums[i];       // add new element on the right
            windowSum -= nums[i - k];   // remove element that fell off the left
            maxSum = Math.max(maxSum, windowSum);
        }

        return maxSum;
    }

    // ================================================================
    // SLIDING WINDOW TASK 2 (Medium): Longest Substring Without Repeating Characters
    // ================================================================
    // Given a string s, find the length of the longest substring
    // without any repeating characters.
    //
    // Example: "abcabcbb" -> 3  ("abc")
    // Example: "bbbbb" -> 1     ("b")
    // Example: "pwwkew" -> 3    ("wke")
    // Example: "" -> 0
    //
    // Hint: Variable-size sliding window with a HashSet.
    //   - Expand right pointer, adding chars to set
    //   - If char already in set, shrink from left until it's removed
    //   - Track max window size
    //
    // Complexity: O(n) time, O(min(n, alphabet_size)) space.
    //
    static int s2_LongestSubstringWithoutRepeats(String s) {
        HashSet<Character> set = new HashSet<>();
        int left = 0, right = 0;
        int maxWindow = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            while (set.contains(c)) {
                set.remove(s.charAt(left));
                left++;
            }
            set.add(c);
            maxWindow = Math.max(maxWindow, set.size());
        }
        return maxWindow;
    }

    // ================================================================
    // SLIDING WINDOW TASK 3 (Medium): Smallest Subarray with Sum >= Target
    // ================================================================
    // Given an array of positive integers and a target, return the length
    // of the smallest contiguous subarray whose sum is >= target.
    // Return 0 if no such subarray exists.
    //
    // Example: target=7, nums=[2,3,1,2,4,3] -> 2  (subarray [4,3])
    // Example: target=4, nums=[1,4,4] -> 1         (subarray [4])
    // Example: target=11, nums=[1,1,1,1,1] -> 0    (impossible)
    //
    // Hint: Variable-size sliding window.
    //   - Expand right to grow sum
    //   - When sum >= target, shrink from left and track min length
    //
    // Complexity: O(n) time, O(1) space.
    //
//    target=7, [2, 3, 1, 2, 4, 3] -> got=9, expected=2 [FAIL]
//    target=4, [1, 4, 4] -> got=4, expected=1 [FAIL]
//    target=11, [1, 1, 1, 1, 1] -> got=5, expected=0 [FAIL]
//    target=15, [5, 1, 3, 5, 10, 7, 4, 9, 2, 8] -> got=23, expected=2 [FAIL]
//    target=3, [1, 1] -> got=2, expected=0 [FAIL]
    static int s3_SmallestSubarrayWithSumAtLeast(int target, int[] nums) {
        int left = 0;
        int arraySum = 0;
        int minLength = Integer.MAX_VALUE;
        for (int right = 0; right < nums.length; right++) {
            arraySum += nums[right];
            while (arraySum >= target) {
                minLength = Math.min(right - left + 1, minLength);
                arraySum -= nums[left];
                left++;
            }
        }
        return minLength == Integer.MAX_VALUE ? 0 : minLength;
    }

    // ================================================================
    // TEST CHECKS
    // ================================================================

    private static void runP1Checks() {
        int[][] tests = {{1,2,3,4}, {1,1,1,1,1}, {3,1,2,10,1}, {5}};
        int[][] expected = {{1,3,6,10}, {1,2,3,4,5}, {3,4,6,16,17}, {5}};

        System.out.println("P1: Running Sum");
        boolean allOk = true;
        for (int i = 0; i < tests.length; i++) {
            int[] got = p1_RunningSum(tests[i]);
            boolean ok = got != null && Arrays.equals(got, expected[i]);
            if (!ok) allOk = false;
            System.out.printf("  %s -> got=%s, expected=%s [%s]%n",
                    Arrays.toString(tests[i]),
                    got == null ? "null" : Arrays.toString(got),
                    Arrays.toString(expected[i]),
                    ok ? "OK" : "FAIL");
        }
        if (!allOk) System.out.println("  Implement p1_RunningSum and run again.");
    }

    private static void runP2Checks() {
        int[][] tests = {{10,4,8,3}, {1}, {1,2,3}};
        int[][] expected = {{15,1,11,22}, {0}, {5,2,3}};

        System.out.println("P2: Left and Right Sum Differences");
        boolean allOk = true;
        for (int i = 0; i < tests.length; i++) {
            int[] got = p2_LeftRightSumDifference(tests[i]);
            boolean ok = got != null && Arrays.equals(got, expected[i]);
            if (!ok) allOk = false;
            System.out.printf("  %s -> got=%s, expected=%s [%s]%n",
                    Arrays.toString(tests[i]),
                    got == null ? "null" : Arrays.toString(got),
                    Arrays.toString(expected[i]),
                    ok ? "OK" : "FAIL");
        }
        if (!allOk) System.out.println("  Implement p2_LeftRightSumDifference and run again.");
    }

    private static void runP3Checks() {
        int[][] tests = {
                {0,1,0,2,1,0,1,3,2,1,2,1},
                {4,2,0,3,2,5},
                {1,0,1},
                {3,0,0,2,0,4},
                {}
        };
        int[] expected = {6, 9, 1, 10, 0};

        System.out.println("P3: Trapping Rain Water");
        boolean allOk = true;
        for (int i = 0; i < tests.length; i++) {
            int got = p3_TrappingRainWater(tests[i]);
            boolean ok = got == expected[i];
            if (!ok) allOk = false;
            System.out.printf("  %s -> got=%d, expected=%d [%s]%n",
                    Arrays.toString(tests[i]), got, expected[i],
                    ok ? "OK" : "FAIL");
        }
        if (!allOk) System.out.println("  Implement p3_TrappingRainWater and run again.");
    }

    private static void runS1Checks() {
        int[][] arrays = {{2,1,5,1,3,2}, {2,3,4,1,5}, {1,1,1}, {4,3,2,1,7,8}};
        int[] ks = {3, 2, 2, 3};
        int[] expected = {9, 7, 2, 16};

        System.out.println("S1: Max Sum of Subarray of Size K");
        boolean allOk = true;
        for (int i = 0; i < arrays.length; i++) {
            int got = s1_MaxSumSubarrayOfSizeK(arrays[i], ks[i]);
            boolean ok = got == expected[i];
            if (!ok) allOk = false;
            System.out.printf("  %s, k=%d -> got=%d, expected=%d [%s]%n",
                    Arrays.toString(arrays[i]), ks[i], got, expected[i],
                    ok ? "OK" : "FAIL");
        }
        if (!allOk) System.out.println("  Implement s1_MaxSumSubarrayOfSizeK and run again.");
    }

    private static void runS2Checks() {
        String[] tests = {"abcabcbb", "bbbbb", "pwwkew", "", "abcdef", "abba"};
        int[] expected = {3, 1, 3, 0, 6, 2};

        System.out.println("S2: Longest Substring Without Repeating Characters");
        boolean allOk = true;
        for (int i = 0; i < tests.length; i++) {
            int got = s2_LongestSubstringWithoutRepeats(tests[i]);
            boolean ok = got == expected[i];
            if (!ok) allOk = false;
            System.out.printf("  \"%s\" -> got=%d, expected=%d [%s]%n",
                    tests[i], got, expected[i],
                    ok ? "OK" : "FAIL");
        }
        if (!allOk) System.out.println("  Implement s2_LongestSubstringWithoutRepeats and run again.");
    }

    private static void runS3Checks() {
        int[] targets = {7, 4, 11, 15, 3};
        int[][] arrays = {{2,3,1,2,4,3}, {1,4,4}, {1,1,1,1,1}, {5,1,3,5,10,7,4,9,2,8}, {1,1}};
        int[] expected = {2, 1, 0, 2, 0};

        System.out.println("S3: Smallest Subarray with Sum >= Target");
        boolean allOk = true;
        for (int i = 0; i < targets.length; i++) {
            int got = s3_SmallestSubarrayWithSumAtLeast(targets[i], arrays[i]);
            boolean ok = got == expected[i];
            if (!ok) allOk = false;
            System.out.printf("  target=%d, %s -> got=%d, expected=%d [%s]%n",
                    targets[i], Arrays.toString(arrays[i]), got, expected[i],
                    ok ? "OK" : "FAIL");
        }
        if (!allOk) System.out.println("  Implement s3_SmallestSubarrayWithSumAtLeast and run again.");
    }
}

