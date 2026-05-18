import java.util.*;

/**
 * ============================================================
 * TOPIC PRACTICE: Binary Search, Linked Lists, Recursion
 * ============================================================
 */
public class TopicPractice {

    public static void main(String[] args) {
        System.out.println("═══════════════════════════════════════════");
        System.out.println("  TOPIC PRACTICE: Binary Search, Linked Lists, Recursion");
        System.out.println("═══════════════════════════════════════════");
        System.out.println();

        System.out.println("─── BINARY SEARCH ───");
        System.out.println();
        runBS1Checks();
        System.out.println();
        runBS2Checks();
        System.out.println();
        runBS3Checks();
        System.out.println();

        System.out.println("─── LINKED LISTS ───");
        System.out.println();
        runLL1Checks();
        System.out.println();
        runLL2Checks();
        System.out.println();

        System.out.println("─── RECURSION / BACKTRACKING ───");
        System.out.println();
        runR1Checks();
        System.out.println();
        runR2Checks();
    }

    // ================================================================
    // BINARY SEARCH 1 (Easy-Medium): Classic Binary Search
    // ================================================================
    // Given a sorted array and a target, return the index of target.
    // If not found, return -1.
    //
    // Example: nums=[1,3,5,7,9,11], target=7 -> 3
    // Example: nums=[1,3,5,7,9,11], target=4 -> -1
    //
    // Must be O(log n) — no linear scan!
    //
    // Hint:
    //   left=0, right=length-1
    //   while (left <= right):
    //     mid = left + (right - left) / 2   (avoids overflow vs (left+right)/2)
    //     if nums[mid] == target -> return mid
    //     if nums[mid] < target  -> left = mid + 1
    //     else                   -> right = mid - 1
    //
    static int bs1_BinarySearch(int[] nums, int target) {
        int left = 0, right = nums.length -1;
        int mid = -1;
        while (left <= right) {
            mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = right - 1;
            }
        }
        return -1;
    }

    // ================================================================
    // BINARY SEARCH 2 (Medium): First and Last Position (LeetCode #34)
    // ================================================================
    // Given a sorted array and a target, return [firstIndex, lastIndex].
    // If not found, return [-1, -1].
    //
    // Example: nums=[5,7,7,8,8,10], target=8 -> [3,4]
    // Example: nums=[5,7,7,8,8,10], target=6 -> [-1,-1]
    // Example: nums=[], target=0 -> [-1,-1]
    //
    // Must be O(log n) — run binary search twice:
    //   once to find the FIRST occurrence (when found, keep searching LEFT)
    //   once to find the LAST occurrence (when found, keep searching RIGHT)
    //
    static int[] bs2_FirstAndLastPosition(int[] nums, int target) {
        int first = -1, last = -1;

        // Search 1: find FIRST occurrence (bias LEFT when found)
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                first = mid;        // record it
                right = mid - 1;    // but keep searching LEFT for an earlier one
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        // Search 2: find LAST occurrence (bias RIGHT when found)
        left = 0;
        right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                last = mid;         // record it
                left = mid + 1;     // but keep searching RIGHT for a later one
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return new int[] { first, last };
    }

    // ================================================================
    // BINARY SEARCH 3 (Medium): Search in Rotated Sorted Array (LeetCode #33)
    // ================================================================
    // A sorted array was rotated at some pivot.
    // Example: [0,1,2,4,5,6,7] rotated at pivot 4 -> [4,5,6,7,0,1,2]
    //
    // Given the rotated array and a target, return its index or -1.
    //
    // Example: nums=[4,5,6,7,0,1,2], target=0 -> 4
    // Example: nums=[4,5,6,7,0,1,2], target=3 -> -1
    // Example: nums=[1], target=1 -> 0
    //
    // Must be O(log n).
    //
    // Hint: At each step, ONE half is always sorted. Check if target
    // is in the sorted half. If yes, search there. Otherwise, search the other half.
    //
    static int bs3_SearchRotatedArray(int[] nums, int target) {
        int left = 0, right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) return mid;

            // Check which half is sorted
            if (nums[left] <= nums[mid]) {
                // LEFT half is sorted [left..mid]
                if (target >= nums[left] && target < nums[mid]) {
                    // target is in the sorted left half
                    right = mid - 1;
                } else {
                    // target must be in the right half
                    left = mid + 1;
                }
            } else {
                // RIGHT half is sorted [mid..right]
                if (target > nums[mid] && target <= nums[right]) {
                    // target is in the sorted right half
                    left = mid + 1;
                } else {
                    // target must be in the left half
                    right = mid - 1;
                }
            }
        }

        return -1;
    }

    // ================================================================
    // LINKED LIST helpers
    // ================================================================
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    private static ListNode buildList(int[] vals) {
        if (vals.length == 0) return null;
        ListNode head = new ListNode(vals[0]);
        ListNode curr = head;
        for (int i = 1; i < vals.length; i++) {
            curr.next = new ListNode(vals[i]);
            curr = curr.next;
        }
        return head;
    }

    private static int[] listToArray(ListNode head) {
        List<Integer> list = new ArrayList<>();
        while (head != null) {
            list.add(head.val);
            head = head.next;
        }
        return list.stream().mapToInt(i -> i).toArray();
    }

    // ================================================================
    // LINKED LIST 1 (Medium): Reverse a Linked List (LeetCode #206)
    // ================================================================
    // Reverse a singly linked list.
    //
    // Example: [1,2,3,4,5] -> [5,4,3,2,1]
    // Example: [1] -> [1]
    // Example: [] -> []
    //
    // Hint: Use 3 pointers: prev, curr, next.
    //   prev = null, curr = head
    //   while (curr != null):
    //     next = curr.next     // save next
    //     curr.next = prev     // reverse the link
    //     prev = curr          // advance prev
    //     curr = next          // advance curr
    //   return prev
    //
    static ListNode ll1_ReverseList(ListNode head) {
        // TODO: implement
        return head;
    }

    // ================================================================
    // LINKED LIST 2 (Medium): Detect Cycle (LeetCode #141)
    // ================================================================
    // Return true if the linked list has a cycle, false otherwise.
    //
    // Hint: Floyd's Tortoise and Hare algorithm.
    //   slow moves 1 step, fast moves 2 steps.
    //   If they ever meet, there's a cycle.
    //   If fast reaches null, no cycle.
    //
    static boolean ll2_HasCycle(ListNode head) {
        // TODO: implement
        return false;
    }

    // ================================================================
    // RECURSION 1 (Medium): Generate All Subsets (LeetCode #78)
    // ================================================================
    // Given an array of distinct integers, return all possible subsets.
    //
    // Example: [1,2,3] -> [[], [1], [2], [3], [1,2], [1,3], [2,3], [1,2,3]]
    // Example: [0] -> [[], [0]]
    //
    // Hint: For each element, you have 2 choices: include it or skip it.
    // Use backtracking: add element, recurse, remove element (backtrack).
    //
    static List<List<Integer>> r1_Subsets(int[] nums) {
        // TODO: implement
        return null;
    }

    // ================================================================
    // RECURSION 2 (Medium): Generate Valid Parentheses (LeetCode #22)
    // ================================================================
    // Given n pairs of parentheses, generate all valid combinations.
    //
    // Example: n=3 -> ["((()))", "(()())", "(())()", "()(())", "()()()"]
    // Example: n=1 -> ["()"]
    // Example: n=2 -> ["(())", "()()"]
    //
    // Hint: Track open count and close count.
    //   - Can add '(' if openCount < n
    //   - Can add ')' if closeCount < openCount
    //   - Base case: string length == 2*n -> add to result
    //
    static List<String> r2_GenerateParentheses(int n) {
        // TODO: implement
        return null;
    }

    // ================================================================
    // TEST CHECKS
    // ================================================================

    private static void runBS1Checks() {
        int[][] arrays = {{1,3,5,7,9,11}, {1,3,5,7,9,11}, {2,4,6,8}, {1}, {1}};
        int[] targets = {7, 4, 8, 1, 2};
        int[] expected = {3, -1, 3, 0, -1};

        System.out.println("BS1: Classic Binary Search");
        boolean allOk = true;
        for (int i = 0; i < arrays.length; i++) {
            int got = bs1_BinarySearch(arrays[i], targets[i]);
            boolean ok = got == expected[i];
            if (!ok) allOk = false;
            System.out.printf("  %s, target=%d -> got=%d, expected=%d [%s]%n",
                    Arrays.toString(arrays[i]), targets[i], got, expected[i],
                    ok ? "OK" : "FAIL");
        }
        if (!allOk) System.out.println("  Implement bs1_BinarySearch and run again.");
    }

    private static void runBS2Checks() {
        int[][] arrays = {{5,7,7,8,8,10}, {5,7,7,8,8,10}, {}, {1}, {1,1,1,1}};
        int[] targets = {8, 6, 0, 1, 1};
        int[][] expected = {{3,4}, {-1,-1}, {-1,-1}, {0,0}, {0,3}};

        System.out.println("BS2: First and Last Position");
        boolean allOk = true;
        for (int i = 0; i < arrays.length; i++) {
            int[] got = bs2_FirstAndLastPosition(arrays[i], targets[i]);
            boolean ok = got != null && Arrays.equals(got, expected[i]);
            if (!ok) allOk = false;
            System.out.printf("  %s, target=%d -> got=%s, expected=%s [%s]%n",
                    Arrays.toString(arrays[i]), targets[i],
                    got == null ? "null" : Arrays.toString(got),
                    Arrays.toString(expected[i]),
                    ok ? "OK" : "FAIL");
        }
        if (!allOk) System.out.println("  Implement bs2_FirstAndLastPosition and run again.");
    }

    private static void runBS3Checks() {
        int[][] arrays = {{4,5,6,7,0,1,2}, {4,5,6,7,0,1,2}, {1}, {3,1}, {2,3,1}};
        int[] targets = {0, 3, 1, 1, 3};
        int[] expected = {4, -1, 0, 1, 1};

        System.out.println("BS3: Search in Rotated Sorted Array");
        boolean allOk = true;
        for (int i = 0; i < arrays.length; i++) {
            int got = bs3_SearchRotatedArray(arrays[i], targets[i]);
            boolean ok = got == expected[i];
            if (!ok) allOk = false;
            System.out.printf("  %s, target=%d -> got=%d, expected=%d [%s]%n",
                    Arrays.toString(arrays[i]), targets[i], got, expected[i],
                    ok ? "OK" : "FAIL");
        }
        if (!allOk) System.out.println("  Implement bs3_SearchRotatedArray and run again.");
    }

    private static void runLL1Checks() {
        int[][] tests = {{1,2,3,4,5}, {1}, {}};
        int[][] expected = {{5,4,3,2,1}, {1}, {}};

        System.out.println("LL1: Reverse Linked List");
        boolean allOk = true;
        for (int i = 0; i < tests.length; i++) {
            ListNode head = buildList(tests[i]);
            ListNode result = ll1_ReverseList(head);
            int[] got = listToArray(result);
            boolean ok = Arrays.equals(got, expected[i]);
            if (!ok) allOk = false;
            System.out.printf("  %s -> got=%s, expected=%s [%s]%n",
                    Arrays.toString(tests[i]), Arrays.toString(got),
                    Arrays.toString(expected[i]),
                    ok ? "OK" : "FAIL");
        }
        if (!allOk) System.out.println("  Implement ll1_ReverseList and run again.");
    }

    private static void runLL2Checks() {
        System.out.println("LL2: Detect Cycle");
        boolean allOk = true;

        // Test 1: no cycle
        ListNode h1 = buildList(new int[]{1,2,3,4});
        boolean got1 = ll2_HasCycle(h1);
        boolean ok1 = !got1;
        if (!ok1) allOk = false;
        System.out.printf("  [1,2,3,4] (no cycle) -> got=%s, expected=false [%s]%n", got1, ok1 ? "OK" : "FAIL");

        // Test 2: cycle at position 1
        ListNode h2 = buildList(new int[]{1,2,3,4});
        ListNode tail2 = h2.next.next.next; // node 4
        tail2.next = h2.next;               // 4 -> 2 (cycle)
        boolean got2 = ll2_HasCycle(h2);
        boolean ok2 = got2;
        if (!ok2) allOk = false;
        System.out.printf("  [1,2,3,4] (cycle 4->2) -> got=%s, expected=true [%s]%n", got2, ok2 ? "OK" : "FAIL");

        // Test 3: single node, no cycle
        ListNode h3 = buildList(new int[]{1});
        boolean got3 = ll2_HasCycle(h3);
        boolean ok3 = !got3;
        if (!ok3) allOk = false;
        System.out.printf("  [1] (no cycle) -> got=%s, expected=false [%s]%n", got3, ok3 ? "OK" : "FAIL");

        // Test 4: single node, cycle to itself
        ListNode h4 = new ListNode(1);
        h4.next = h4;
        boolean got4 = ll2_HasCycle(h4);
        boolean ok4 = got4;
        if (!ok4) allOk = false;
        System.out.printf("  [1] (cycle 1->1) -> got=%s, expected=true [%s]%n", got4, ok4 ? "OK" : "FAIL");

        // Test 5: null
        boolean got5 = ll2_HasCycle(null);
        boolean ok5 = !got5;
        if (!ok5) allOk = false;
        System.out.printf("  null -> got=%s, expected=false [%s]%n", got5, ok5 ? "OK" : "FAIL");

        if (!allOk) System.out.println("  Implement ll2_HasCycle and run again.");
    }

    private static void runR1Checks() {
        System.out.println("R1: Generate All Subsets");
        boolean allOk = true;

        // Test 1: [1,2,3]
        List<List<Integer>> got1 = r1_Subsets(new int[]{1,2,3});
        boolean ok1 = got1 != null && got1.size() == 8;
        if (!ok1) allOk = false;
        System.out.printf("  [1,2,3] -> %s subsets, expected 8 [%s]%n",
                got1 == null ? "null" : got1.size(), ok1 ? "OK" : "FAIL");

        // Test 2: [0]
        List<List<Integer>> got2 = r1_Subsets(new int[]{0});
        boolean ok2 = got2 != null && got2.size() == 2;
        if (!ok2) allOk = false;
        System.out.printf("  [0] -> %s subsets, expected 2 [%s]%n",
                got2 == null ? "null" : got2.size(), ok2 ? "OK" : "FAIL");

        // Test 3: []
        List<List<Integer>> got3 = r1_Subsets(new int[]{});
        boolean ok3 = got3 != null && got3.size() == 1;
        if (!ok3) allOk = false;
        System.out.printf("  [] -> %s subsets, expected 1 [%s]%n",
                got3 == null ? "null" : got3.size(), ok3 ? "OK" : "FAIL");

        // Test 4: [1,2]
        List<List<Integer>> got4 = r1_Subsets(new int[]{1,2});
        boolean ok4 = got4 != null && got4.size() == 4;
        if (!ok4) allOk = false;
        System.out.printf("  [1,2] -> %s subsets, expected 4 [%s]%n",
                got4 == null ? "null" : got4.size(), ok4 ? "OK" : "FAIL");

        if (!allOk) System.out.println("  Implement r1_Subsets and run again.");
    }

    private static void runR2Checks() {
        System.out.println("R2: Generate Valid Parentheses");
        boolean allOk = true;

        List<String> got1 = r2_GenerateParentheses(1);
        boolean ok1 = got1 != null && got1.size() == 1 && got1.contains("()");
        if (!ok1) allOk = false;
        System.out.printf("  n=1 -> %s, expected [\"()\"] [%s]%n",
                got1 == null ? "null" : got1, ok1 ? "OK" : "FAIL");

        List<String> got2 = r2_GenerateParentheses(2);
        boolean ok2 = got2 != null && got2.size() == 2;
        if (!ok2) allOk = false;
        System.out.printf("  n=2 -> %d combinations, expected 2 [%s]%n",
                got2 == null ? 0 : got2.size(), ok2 ? "OK" : "FAIL");

        List<String> got3 = r2_GenerateParentheses(3);
        boolean ok3 = got3 != null && got3.size() == 5;
        if (!ok3) allOk = false;
        System.out.printf("  n=3 -> %d combinations, expected 5 [%s]%n",
                got3 == null ? 0 : got3.size(), ok3 ? "OK" : "FAIL");

        List<String> got4 = r2_GenerateParentheses(4);
        boolean ok4 = got4 != null && got4.size() == 14;
        if (!ok4) allOk = false;
        System.out.printf("  n=4 -> %d combinations, expected 14 [%s]%n",
                got4 == null ? 0 : got4.size(), ok4 ? "OK" : "FAIL");

        if (!allOk) System.out.println("  Implement r2_GenerateParentheses and run again.");
    }
}



