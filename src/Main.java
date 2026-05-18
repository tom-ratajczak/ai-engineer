import java.util.*;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Day 1 - HackerRank Practice (Java)");
        System.out.println("Task 1: Weird or Not Weird");
        System.out.println("Task 2: Sum of multiples of 3 or 5 below N");
        System.out.println("Task 3: Palindrome Number (no String conversion)");
        System.out.println("Task 4: Count vowels in a String");
        System.out.println("Task 5: Anagram Check (ignore case and spaces)");
        System.out.println("Task 6: First non-repeating character");
        System.out.println("Task 7: Second largest distinct number in an array");
        System.out.println("Task 8: Count values that appear at least twice");
        System.out.println("Task 9: Two Sum - return indices of pair summing to target");
        System.out.println("Task 10: Longest consecutive sequence length");
        System.out.println("Task 11: Move zeroes to end (in-place, preserve order)");
        System.out.println("Task 12: Valid parentheses (balanced brackets)");
        System.out.println("Task 13: Rotate array right by k steps (in-place)");
        System.out.println("Task 14: Group anagrams together");
        System.out.println("Task 15: Maximum subarray sum (Kadane's algorithm)");
        System.out.println("Task 16: Merge overlapping intervals");
        System.out.println();
        System.out.println("=== DYNAMIC PROGRAMMING LESSON ===");
        System.out.println("DP Task A: Climbing Stairs");
        System.out.println("DP Task B: Coin Change (min coins)");
        System.out.println("DP Task C: Longest Increasing Subsequence");
        System.out.println();

        runTask1Checks();
        System.out.println();
        runTask2Checks();
        System.out.println();
        runTask3Checks();
        System.out.println();
        runTask4Checks();
        System.out.println();
        runTask5Checks();
        System.out.println();
        runTask6Checks();
        System.out.println();
        runTask7Checks();
        System.out.println();
        runTask8Checks();
        System.out.println();
        runTask9Checks();
        System.out.println();
        runTask10Checks();
        System.out.println();
        runTask11Checks();
        System.out.println();
        runTask12Checks();
        System.out.println();
        runTask13Checks();
        System.out.println();
        runTask14Checks();
        System.out.println();
        runTask15Checks();
        System.out.println();
        runTask16Checks();
        System.out.println();
        System.out.println("=== DP TASKS ===");
        System.out.println();
        runDpAChecks();
        System.out.println();
        runDpBChecks();
        System.out.println();
        runDpCChecks();
    }

    // Task 1 (Conditionals):
    // - If n is odd -> "Weird"
    // - If n is even and in [2,5] -> "Not Weird"
    // - If n is even and in [6,20] -> "Weird"
    // - If n is even and > 20 -> "Not Weird"
    static String task1WeirdOrNotWeird(int n) {
        if (n % 2 == 1) {
            return "Weird";
        } else {
            if (n >= 2 && n <= 5) {
                return "Not Weird";
            } else if (n >= 6 && n <= 20) {
                return "Weird";
            } else if ( n > 20){
                return "Not Weird";
            }
        }
        return "Not Weird";
    }

    // Task 2 (Loops + modulo): return sum of numbers i where 1 <= i < n and i % 3 == 0 or i % 5 == 0.
    static int task2SumMultiples3Or5BelowN(int n) {
        int sum = 0;
        for (int i = 1; i < n; i++) {
            if (i % 3 == 0 || i % 5 == 0) {
                sum += i;
            }
        }
        return sum;
    }

    // Task 3: return true if n is a palindrome number (e.g., 121), false otherwise.
    // Constraint drill: solve without converting to String.
    static boolean task3IsPalindromeNumber(int n) {
        if (n < 0) {
            return false;
        }

        int original = n;
        int reversed = 0;

        while (n > 0) {
            reversed = reversed * 10 + (n % 10);
            n /= 10;
        }

        return original == reversed;
    }

    // Task 4: count vowels in s (a, e, i, o, u), case-insensitive.
    static int task4CountVowels(String s) {
        String vowelsStr = "aeiouAEIOU";
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (vowelsStr.contains(String.valueOf(s.charAt(i)))) {
                count++;
            }
        }
        return count;
    }

    // Task 5: return true if a and b are anagrams after ignoring spaces and case.
    static boolean task5AreAnagrams(String a, String b) {
        String normalizedA = a.replace(" ", "").toLowerCase();
        String normalizedB = b.replace(" ", "").toLowerCase();

        if (normalizedA.length() != normalizedB.length()) {
            return false;
        }

        HashMap<Character, Integer> chars = new HashMap<>();
        for (int i = 0; i < normalizedA.length(); i++) {
            char c = normalizedA.charAt(i);
            chars.put(c, chars.getOrDefault(c, 0) + 1);
        }

        for (int i = 0; i < normalizedB.length(); i++) {
            char c = normalizedB.charAt(i);
            int count = chars.getOrDefault(c, 0);
            if (count == 0) {
                return false;
            }
            if (count == 1) {
                chars.remove(c);
            } else {
                chars.put(c, count - 1);
            }
        }

        return chars.isEmpty();
    }

    // Task 6: return the first non-repeating character in s, or '#' if none exists.
    static char task6FirstNonRepeatingChar(String s) {
        HashMap<Character, Integer> chars = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            Character c = s.charAt(i);
            chars.put(c, chars.getOrDefault(c, 0) + 1);
        }
        for (int i = 0; i < s.length(); i++) {
            if (chars.get(s.charAt(i)) == 1) {
                return s.charAt(i);
            }
        }
        return '#';
    }

    // Task 7: return the second largest distinct value, or -1 if it does not exist.
    static int task7SecondLargestDistinct(int[] arr) {
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            first = Math.max(arr[i], first);
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < first) {
                if (arr[i] > second) {
                    second = arr[i];
                }
            }
        }
        return second == Integer.MIN_VALUE ? -1 : second;
    }

    // Task 8: return how many distinct values appear at least twice.
    // Example: [1,1,2,3,3,3] -> 2 (values 1 and 3).
    static int task8CountDistinctAppearingAtLeastTwice(int[] arr) {
        int total = 0;
        HashMap<Integer,Integer> numbers = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int count = numbers.getOrDefault(arr[i], 0);
            numbers.put(arr[i], count + 1);
        }
        for (Map.Entry<Integer, Integer> entry: numbers.entrySet()) {
            if (entry.getValue() >= 2) {
                total += 1;
            }
        }
        return total;
    }

    // Task 9 (Easy-Medium): given an array and a target, return the indices of the two numbers
    // that add up to target. Return [-1, -1] if no such pair exists.
    // Each input has at most one solution. You may not use the same element twice.
    // Example: nums=[2,7,11,15], target=9 -> [0,1]
    static int[] task9TwoSum(int[] nums, int target) {
        HashMap<Integer, Integer> indeces = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int partner = target - nums[i];
            if (indeces.getOrDefault(partner, -1) != -1
                && indeces.get(partner) != i)
                return new int[] { indeces.get(partner), i};

            indeces.put(nums[i], i);
        }
        return new int[] { -1, -1 };
    }

    // Task 10 (Easy-Medium): return the length of the longest consecutive element sequence.
    // Elements do not need to be adjacent in the array.
    // Example: [100,4,200,1,3,2] -> 4 (sequence 1,2,3,4)
    static int task10LongestConsecutiveSequence(int[] nums) {
        int length = 0;
        HashSet<Integer> set = new HashSet<>();
        for (int num: nums) {
            set.add(num);
        }
        for (int num: set) {
            if (!set.contains(num - 1)) {
                int next = num;
                int count = 1;
                while (set.contains(next + 1)) {
                    next  += 1;
                    count += 1;
                }
                length = Math.max(count, length);
            }
        }
        return length;
    }

    // Task 11 (Easy-Medium): move all zeroes to the end of the array in-place,
    // keeping the relative order of non-zero elements.
    // Example: [0,1,0,3,12] -> [1,3,12,0,0]
    // Must be done in-place (modify the array, don't return a new one).
    // [4, 0, 5, 0, 0, 6]
    static void task11MoveZeroesToEnd(int[] nums) {
        if (nums.length < 2) {
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                for (int j = 0; j < nums.length - 1; j++) {
                    if (nums[j] == 0) {
//                        System.out.println("swapping " + nums[j] + " with " + nums[j + 1] + " array: " + Arrays.toString(nums));
                        int tmp = nums[j + 1];
                        nums[j + 1] = nums[j];
                        nums[j] = tmp;
                    }
                }
            }
        }
    }

    // Task 12 (Medium): given a string containing '(', ')', '{', '}', '[', ']',
    // return true if the brackets are valid (correctly opened and closed in order).
    // Examples: "()" -> true, "()[]{}" -> true, "(]" -> false, "([)]" -> false, "{[]}" -> true
    static boolean task12ValidParentheses(String s) {
        String OPEN = "({[";
        String CLOSE = ")}]";
        Stack<Character> opened = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            String c = String.valueOf(s.charAt(i));
            if (OPEN.contains(c)) {
               opened.push(s.charAt(i));
            } else if (CLOSE.contains(c)) {
                int close = CLOSE.indexOf(s.charAt(i));
                int open = -1;
                if (!opened.isEmpty()) {
                    open = OPEN.indexOf(opened.pop());
                }
                if (close != open) {
                    return false;
                }
            }
        }
        return opened.isEmpty();
    }

    // Task 13 (Medium): rotate array to the right by k steps, in-place.
    // Example: nums=[1,2,3,4,5,6,7], k=3 -> [5,6,7,1,2,3,4]
    // Example: nums=[1,2,3], k=5 -> [2,3,1]  (k can be > length)
    static void task13RotateArray(int[] nums, int k) {
        if (nums == null || nums.length <= 1) return;
        k = k % nums.length;        // handle k > length
        if (k == 0) return;

        // Step 1: reverse entire array
        // [1,2,3,4,5,6,7] -> [7,6,5,4,3,2,1]
        reverse(nums, 0, nums.length - 1);

        // Step 2: reverse first k elements
        // [7,6,5,4,3,2,1] -> [5,6,7,4,3,2,1]
        reverse(nums, 0, k - 1);

        // Step 3: reverse remaining elements
        // [5,6,7,4,3,2,1] -> [5,6,7,1,2,3,4]
        reverse(nums, k, nums.length - 1);
    }


    // Task 14 (Medium): group strings that are anagrams of each other.
    // Return a list of groups (order of groups and within groups does not matter).
    // Example: ["eat","tea","tan","ate","nat","bat"] ->
    //   [["eat","tea","ate"], ["tan","nat"], ["bat"]]
    static List<List<String>> task14GroupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for (String s : strs) {
            char[] chars = s.toCharArray();    // "eat" -> ['e','a','t']
            Arrays.sort(chars);                // ['e','a','t'] -> ['a','e','t']
            String key = new String(chars);    // "aet"
            map.computeIfAbsent(key, x -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(map.values());
    }

    // Task 15 (Medium): find the contiguous subarray with the largest sum and return that sum.
    // The array will have at least one element.
    // Example: [-2,1,-3,4,-1,2,1,-5,4] -> 6  (subarray [4,-1,2,1])
    // Example: [1] -> 1
    // Example: [-1,-2,-3] -> -1  (best single element)
    static int task15MaxSubarraySum(int[] nums) {
        int maxSum = nums[0];
        int currentSum = nums[0];
        for (int i = 1; i < nums.length; i++) {
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSum = Math.max(currentSum, maxSum);
        }
        return maxSum;
    }

    // Task 16 (Medium): given a list of intervals [start, end], merge all overlapping intervals.
    // Return the merged result sorted by start.
    // Example: [[1,3],[2,6],[8,10],[15,18]] -> [[1,6],[8,10],[15,18]]
    // Example: [[1,4],[4,5]] -> [[1,5]]
    static int[][] task16MergeIntervals(int[][] intervals) {
        if (intervals == null || intervals.length <= 1) return intervals;

        // Step 1: sort by start time
        // [[2,6],[1,3],[8,10]] -> [[1,3],[2,6],[8,10]]
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        // Step 2: merge overlapping intervals
        List<int[]> merged = new ArrayList<>();
        merged.add(intervals[0]);              // start with the first interval

        for (int i = 1; i < intervals.length; i++) {
            int[] last = merged.getLast();  // last merged interval

            if (intervals[i][0] <= last[1]) {
                // overlapping: extend the end
                // e.g. last=[1,3], current=[2,6] -> last becomes [1,6]
                last[1] = Math.max(last[1], intervals[i][1]);
            } else {
                // no overlap: add as new interval
                merged.add(intervals[i]);
            }
        }

        // Step 3: convert List back to array
        return merged.toArray(new int[0][]);
    }

    private static void runTask1Checks() {
        int[] tests = {1, 2, 3, 4, 6, 20, 22, 25};
        boolean implemented = true;

        System.out.println("Task 1 checks:");
        for (int n : tests) {
            String got = task1WeirdOrNotWeird(n);
            String expected = task1Reference(n);

            if ("TODO".equals(got)) {
                implemented = false;
                System.out.printf("- n=%d -> TODO (expected: %s)%n", n, expected);
            } else {
                String status = got.equals(expected) ? "OK" : "FAIL";
                System.out.printf("- n=%d -> got=%s, expected=%s [%s]%n", n, got, expected, status);
            }
        }

        if (!implemented) {
            System.out.println("Implement task1WeirdOrNotWeird(int n) and run again.");
        }
    }

    private static void runTask2Checks() {
        int[] tests = {1, 2, 6, 10, 16, 20};
        boolean implemented = true;

        System.out.println("Task 2 checks:");
        for (int n : tests) {
            int got = task2SumMultiples3Or5BelowN(n);
            int expected = task2Reference(n);

            if (got == Integer.MIN_VALUE) {
                implemented = false;
                System.out.printf("- n=%d -> TODO (expected: %d)%n", n, expected);
            } else {
                String status = got == expected ? "OK" : "FAIL";
                System.out.printf("- n=%d -> got=%d, expected=%d [%s]%n", n, got, expected, status);
            }
        }

        if (!implemented) {
            System.out.println("Implement task2SumMultiples3Or5BelowN(int n) and run again.");
        }
    }

    private static void runTask3Checks() {
        int[] tests = {0, 7, 10, 11, 121, 123, 1221, 12321};
        boolean implemented = true;

        System.out.println("Task 3 checks:");
        for (int n : tests) {
            boolean got = task3IsPalindromeNumber(n);
            boolean expected = task3Reference(n);

            if (!got && expected) {
                implemented = false;
            }

            String status = got == expected ? "OK" : "FAIL";
            System.out.printf("- n=%d -> got=%s, expected=%s [%s]%n", n, got, expected, status);
        }

        if (!implemented) {
            System.out.println("Implement task3IsPalindromeNumber(int n) and run again.");
        }
    }

    private static void runTask4Checks() {
        String[] tests = {"", "rhythm", "JAVA", "HackerRank", "AeiOu", "copilot"};
        boolean implemented = true;

        System.out.println("Task 4 checks:");
        for (String s : tests) {
            int got = task4CountVowels(s);
            int expected = task4Reference(s);

            if (got == Integer.MIN_VALUE) {
                implemented = false;
                System.out.printf("- s=\"%s\" -> TODO (expected: %d)%n", s, expected);
            } else {
                String status = got == expected ? "OK" : "FAIL";
                System.out.printf("- s=\"%s\" -> got=%d, expected=%d [%s]%n", s, got, expected, status);
            }
        }

        if (!implemented) {
            System.out.println("Implement task4CountVowels(String s) and run again.");
        }
    }

    private static void runTask5Checks() {
        String[][] tests = {
                {"listen", "silent"},
                {"rail safety", "fairy tales"},
                {"Dormitory", "Dirty room"},
                {"java", "python"},
                {"a gentleman", "elegant man"},
                {"hello", "world"}
        };
        boolean hasFailures = false;

        System.out.println("Task 5 checks:");
        for (String[] pair : tests) {
            boolean got = task5AreAnagrams(pair[0], pair[1]);
            boolean expected = task5Reference(pair[0], pair[1]);
            String status = got == expected ? "OK" : "FAIL";
            if (got != expected) {
                hasFailures = true;
            }
            System.out.printf("- a=\"%s\", b=\"%s\" -> got=%s, expected=%s [%s]%n",
                    pair[0], pair[1], got, expected, status);
        }

        if (hasFailures) {
            System.out.println("Review task5AreAnagrams(String a, String b) until all checks are OK.");
        }
    }

    private static void runTask6Checks() {
        String[] tests = {"swiss", "aabbcc", "hacker", "aabbcddef", "", "level"};
        boolean implemented = true;

        System.out.println("Task 6 checks:");
        for (String s : tests) {
            char got = task6FirstNonRepeatingChar(s);
            char expected = task6Reference(s);

            if (got == Character.MIN_VALUE) {
                implemented = false;
                System.out.printf("- s=\"%s\" -> TODO (expected: %s)%n", s, formatChar(expected));
            } else {
                String status = got == expected ? "OK" : "FAIL";
                System.out.printf("- s=\"%s\" -> got=%s, expected=%s [%s]%n",
                        s, formatChar(got), formatChar(expected), status);
            }
        }

        if (!implemented) {
            System.out.println("Implement task6FirstNonRepeatingChar(String s) and run again.");
        }
    }

    private static void runTask7Checks() {
        int[][] tests = {
                {5, 1, 7, 7, 4},
                {10, 10, 10},
                {-3, -1, -2, -2},
                {42},
                {9, 8, 7, 6}
        };
        boolean implemented = true;

        System.out.println("Task 7 checks:");
        for (int[] test : tests) {
            int got = task7SecondLargestDistinct(test);
            int expected = task7Reference(test);

            if (got == Integer.MIN_VALUE) {
                implemented = false;
                System.out.printf("- arr=%s -> TODO (expected: %d)%n", formatIntArray(test), expected);
            } else {
                String status = got == expected ? "OK" : "FAIL";
                System.out.printf("- arr=%s -> got=%d, expected=%d [%s]%n",
                        formatIntArray(test), got, expected, status);
            }
        }

        if (!implemented) {
            System.out.println("Implement task7SecondLargestDistinct(int[] arr) and run again.");
        }
    }

    private static void runTask8Checks() {
        int[][] tests = {
                {1, 1, 2, 3, 3, 3},
                {4, 5, 6},
                {7, 7, 8, 8, 9, 9},
                {2, 2, 2, 2},
                {},
                {-1, -1, 0, 1, 1, 1, 2}
        };
        boolean implemented = true;

        System.out.println("Task 8 checks:");
        for (int[] test : tests) {
            int got = task8CountDistinctAppearingAtLeastTwice(test);
            int expected = task8Reference(test);

            if (got == Integer.MIN_VALUE) {
                implemented = false;
                System.out.printf("- arr=%s -> TODO (expected: %d)%n", formatIntArray(test), expected);
            } else {
                String status = got == expected ? "OK" : "FAIL";
                System.out.printf("- arr=%s -> got=%d, expected=%d [%s]%n",
                        formatIntArray(test), got, expected, status);
            }
        }

        if (!implemented) {
            System.out.println("Implement task8CountDistinctAppearingAtLeastTwice(int[] arr) and run again.");
        }
    }

    private static void runTask9Checks() {
        int[][] arrays = {
                {2, 7, 11, 15},
                {3, 2, 4},
                {3, 3},
                {1, 2, 3, 4, 5},
                {1, 2, 3}
        };
        int[] targets = {9, 6, 6, 10, 100};
        int[][] expected = {
                {0, 1},
                {1, 2},
                {0, 1},
                {-1, -1},
                {-1, -1}
        };
        boolean implemented = true;

        System.out.println("Task 9 checks:");
        for (int i = 0; i < arrays.length; i++) {
            int[] got = task9TwoSum(arrays[i], targets[i]);

            if (got == null) {
                implemented = false;
                System.out.printf("- nums=%s, target=%d -> TODO (expected: %s)%n",
                        formatIntArray(arrays[i]), targets[i], formatIntArray(expected[i]));
            } else {
                boolean ok = got.length == 2 && got[0] == expected[i][0] && got[1] == expected[i][1];
                String status = ok ? "OK" : "FAIL";
                System.out.printf("- nums=%s, target=%d -> got=%s, expected=%s [%s]%n",
                        formatIntArray(arrays[i]), targets[i], formatIntArray(got),
                        formatIntArray(expected[i]), status);
            }
        }

        if (!implemented) {
            System.out.println("Implement task9TwoSum(int[] nums, int target) and run again.");
        }
    }

    private static void runTask10Checks() {
        int[][] tests = {
                {100, 4, 200, 1, 3, 2},
                {0, 3, 7, 2, 5, 8, 4, 6, 0, 1},
                {},
                {1, 1, 1, 1},
                {9, 1, 4, 7, 3, -1, 0, 5, 8, -1, 6},
                {5}
        };
        int[] expected = {4, 9, 0, 1, 7, 1};
        boolean implemented = true;

        System.out.println("Task 10 checks:");
        for (int i = 0; i < tests.length; i++) {
            int got = task10LongestConsecutiveSequence(tests[i]);
            int exp = expected[i];

            if (got == Integer.MIN_VALUE) {
                implemented = false;
                System.out.printf("- nums=%s -> TODO (expected: %d)%n", formatIntArray(tests[i]), exp);
            } else {
                String status = got == exp ? "OK" : "FAIL";
                System.out.printf("- nums=%s -> got=%d, expected=%d [%s]%n",
                        formatIntArray(tests[i]), got, exp, status);
            }
        }

        if (!implemented) {
            System.out.println("Implement task10LongestConsecutiveSequence(int[] nums) and run again.");
        }
    }

    private static void runTask11Checks() {
        int[][] tests = {
                {0, 1, 0, 3, 12},
                {0},
                {1, 2, 3},
                {0, 0, 0, 1},
                {4, 0, 5, 0, 0, 6},
                {}
        };
        int[][] expected = {
                {1, 3, 12, 0, 0},
                {0},
                {1, 2, 3},
                {1, 0, 0, 0},
                {4, 5, 6, 0, 0, 0},
                {}
        };

        System.out.println("Task 11 checks:");
        boolean allOk = true;
        for (int i = 0; i < tests.length; i++) {
            int[] input = tests[i].clone();
            String inputStr = formatIntArray(input);
            task11MoveZeroesToEnd(input);
            boolean ok = Arrays.equals(input, expected[i]);
            if (!ok) allOk = false;
            String status = ok ? "OK" : "FAIL";
            System.out.printf("- input=%s -> got=%s, expected=%s [%s]%n",
                    inputStr, formatIntArray(input), formatIntArray(expected[i]), status);
        }

        if (!allOk) {
            System.out.println("Implement task11MoveZeroesToEnd(int[] nums) and run again.");
        }
    }

    private static void runTask12Checks() {
        String[] tests = {"()", "()[]{}", "(]", "([)]", "{[]}", "", "((", "))", "({[]})", "[({})](]"};
        boolean[] expected = {true, true, false, false, true, true, false, false, true, false};

        System.out.println("Task 12 checks:");
        boolean allOk = true;
        for (int i = 0; i < tests.length; i++) {
            boolean got = task12ValidParentheses(tests[i]);
            boolean exp = expected[i];
            String status = got == exp ? "OK" : "FAIL";
            if (got != exp) allOk = false;
            System.out.printf("- s=\"%s\" -> got=%s, expected=%s [%s]%n",
                    tests[i], got, exp, status);
        }

        if (!allOk) {
            System.out.println("Implement task12ValidParentheses(String s) and run again.");
        }
    }

    private static void runTask13Checks() {
        int[][] arrays = {
                {1, 2, 3, 4, 5, 6, 7},
                {1, 2, 3},
                {-1, -100, 3, 99},
                {1},
                {1, 2}
        };
        int[] ks = {3, 5, 2, 0, 3};
        int[][] expected = {
                {5, 6, 7, 1, 2, 3, 4},
                {2, 3, 1},
                {3, 99, -1, -100},
                {1},
                {2, 1}
        };

        System.out.println("Task 13 checks:");
        boolean allOk = true;
        for (int i = 0; i < arrays.length; i++) {
            int[] input = arrays[i].clone();
            String inputStr = formatIntArray(input);
            task13RotateArray(input, ks[i]);
            boolean ok = Arrays.equals(input, expected[i]);
            if (!ok) allOk = false;
            String status = ok ? "OK" : "FAIL";
            System.out.printf("- input=%s, k=%d -> got=%s, expected=%s [%s]%n",
                    inputStr, ks[i], formatIntArray(input), formatIntArray(expected[i]), status);
        }

        if (!allOk) {
            System.out.println("Implement task13RotateArray(int[] nums, int k) and run again.");
        }
    }

    private static void runTask14Checks() {
        String[][] tests = {
                {"eat", "tea", "tan", "ate", "nat", "bat"},
                {""},
                {"a"},
                {"abc", "bca", "cab", "xyz", "zyx"}
        };

        System.out.println("Task 14 checks:");
        boolean allOk = true;
        for (String[] test : tests) {
            List<List<String>> got = task14GroupAnagrams(test);

            if (got == null) {
                allOk = false;
                List<List<String>> exp = task14Reference(test);
                System.out.printf("- input=%s -> TODO (expected: %d groups)%n",
                        Arrays.toString(test), exp.size());
                continue;
            }

            List<List<String>> exp = task14Reference(test);
            boolean ok = compareAnagramGroups(got, exp);
            if (!ok) allOk = false;
            String status = ok ? "OK" : "FAIL";
            System.out.printf("- input=%s -> %d groups [%s]%n",
                    Arrays.toString(test), got.size(), status);
        }

        if (!allOk) {
            System.out.println("Implement task14GroupAnagrams(String[] strs) and run again.");
        }
    }

    private static void runTask15Checks() {
        int[][] tests = {
                {-2, 1, -3, 4, -1, 2, 1, -5, 4},
                {1},
                {-1, -2, -3},
                {5, 4, -1, 7, 8},
                {-2, -1},
                {1, 2, 3, 4, 5}
        };
        int[] expected = {6, 1, -1, 23, -1, 15};
        boolean implemented = true;

        System.out.println("Task 15 checks:");
        for (int i = 0; i < tests.length; i++) {
            int got = task15MaxSubarraySum(tests[i]);
            int exp = expected[i];

            if (got == Integer.MIN_VALUE) {
                implemented = false;
                System.out.printf("- nums=%s -> TODO (expected: %d)%n", formatIntArray(tests[i]), exp);
            } else {
                String status = got == exp ? "OK" : "FAIL";
                System.out.printf("- nums=%s -> got=%d, expected=%d [%s]%n",
                        formatIntArray(tests[i]), got, exp, status);
            }
        }

        if (!implemented) {
            System.out.println("Implement task15MaxSubarraySum(int[] nums) and run again.");
        }
    }

    private static void runTask16Checks() {
        int[][][] tests = {
                {{1, 3}, {2, 6}, {8, 10}, {15, 18}},
                {{1, 4}, {4, 5}},
                {{1, 4}, {0, 4}},
                {{1, 4}, {2, 3}},
                {{1, 10}},
                {{2, 3}, {4, 5}, {6, 7}, {8, 9}, {1, 10}}
        };
        int[][][] expected = {
                {{1, 6}, {8, 10}, {15, 18}},
                {{1, 5}},
                {{0, 4}},
                {{1, 4}},
                {{1, 10}},
                {{1, 10}}
        };

        System.out.println("Task 16 checks:");
        boolean allOk = true;
        for (int i = 0; i < tests.length; i++) {
            int[][] got = task16MergeIntervals(tests[i]);

            if (got == null) {
                allOk = false;
                System.out.printf("- input=%s -> TODO (expected: %s)%n",
                        format2DArray(tests[i]), format2DArray(expected[i]));
            } else {
                boolean ok = Arrays.deepEquals(got, expected[i]);
                if (!ok) allOk = false;
                String status = ok ? "OK" : "FAIL";
                System.out.printf("- input=%s -> got=%s, expected=%s [%s]%n",
                        format2DArray(tests[i]), format2DArray(got), format2DArray(expected[i]), status);
            }
        }

        if (!allOk) {
            System.out.println("Implement task16MergeIntervals(int[][] intervals) and run again.");
        }
    }

    // Reference solutions for verification checks:

    private static String task1Reference(int n) {
        if (n % 2 != 0) {
            return "Weird";
        }
        if (n >= 2 && n <= 5) {
            return "Not Weird";
        }
        if (n >= 6 && n <= 20) {
            return "Weird";
        }
        return "Not Weird";
    }

    private static int task2Reference(int n) {
        int sum = 0;
        for (int i = 1; i < n; i++) {
            if (i % 3 == 0 || i % 5 == 0) {
                sum += i;
            }
        }
        return sum;
    }

    private static boolean task3Reference(int n) {
        if (n < 0) {
            return false;
        }

        int original = n;
        int reversed = 0;

        while (n > 0) {
            reversed = reversed * 10 + (n % 10);
            n /= 10;
        }

        return original == reversed;
    }

    private static int task4Reference(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = Character.toLowerCase(s.charAt(i));
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                count++;
            }
        }
        return count;
    }

    private static boolean task5Reference(String a, String b) {
        String normalizedA = a.replace(" ", "").toLowerCase();
        String normalizedB = b.replace(" ", "").toLowerCase();

        if (normalizedA.length() != normalizedB.length()) {
            return false;
        }

        HashMap<Character, Integer> counts = new HashMap<>();
        for (int i = 0; i < normalizedA.length(); i++) {
            char c = normalizedA.charAt(i);
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }

        for (int i = 0; i < normalizedB.length(); i++) {
            char c = normalizedB.charAt(i);
            if (!counts.containsKey(c)) {
                return false;
            }
            int next = counts.get(c) - 1;
            if (next == 0) {
                counts.remove(c);
            } else {
                counts.put(c, next);
            }
        }

        return counts.isEmpty();
    }

    private static char task6Reference(String s) {
        HashMap<Character, Integer> counts = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (counts.get(c) == 1) {
                return c;
            }
        }

        return '#';
    }

    private static int task7Reference(int[] arr) {
        if (arr == null || arr.length < 2) {
            return -1;
        }

        Integer first = null;
        Integer second = null;

        for (int value : arr) {
            if (first != null && value == first) {
                continue;
            }

            if (first == null || value > first) {
                second = first;
                first = value;
            } else if ((second == null || value > second) && value != first) {
                second = value;
            }
        }

        return second == null ? -1 : second;
    }

    private static int task8Reference(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }

        HashMap<Integer, Integer> counts = new HashMap<>();
        for (int value : arr) {
            counts.put(value, counts.getOrDefault(value, 0) + 1);
        }

        int repeatedDistinctCount = 0;
        for (int count : counts.values()) {
            if (count >= 2) {
                repeatedDistinctCount++;
            }
        }

        return repeatedDistinctCount;
    }

    private static int[] task9Reference(int[] nums, int target) {
        HashMap<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (seen.containsKey(complement)) {
                return new int[]{seen.get(complement), i};
            }
            seen.put(nums[i], i);
        }
        return new int[]{-1, -1};
    }

    private static int task10Reference(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        java.util.HashSet<Integer> set = new java.util.HashSet<>();
        for (int n : nums) {
            set.add(n);
        }

        int longest = 0;
        for (int n : set) {
            if (!set.contains(n - 1)) {
                int current = n;
                int streak = 1;
                while (set.contains(current + 1)) {
                    current++;
                    streak++;
                }
                longest = Math.max(longest, streak);
            }
        }

        return longest;
    }

    private static void task11Reference(int[] nums) {
        int insertPos = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[insertPos] = nums[i];
                insertPos++;
            }
        }
        while (insertPos < nums.length) {
            nums[insertPos] = 0;
            insertPos++;
        }
    }

    private static boolean task12Reference(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if (c == ')' && top != '(') return false;
                if (c == '}' && top != '{') return false;
                if (c == ']' && top != '[') return false;
            }
        }
        return stack.isEmpty();
    }

    private static void task13Reference(int[] nums, int k) {
        if (nums == null || nums.length <= 1) return;
        k = k % nums.length;
        if (k == 0) return;
        reverse(nums, 0, nums.length - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, nums.length - 1);
    }

    private static void reverse(int[] nums, int left, int right) {
        while (left < right) {
            int tmp = nums[left];
            nums[left] = nums[right];
            nums[right] = tmp;
            left++;
            right--;
        }
    }

    private static List<List<String>> task14Reference(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for (String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            map.computeIfAbsent(key, x -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(map.values());
    }

    private static boolean compareAnagramGroups(List<List<String>> a, List<List<String>> b) {
        if (a.size() != b.size()) return false;
        Set<String> aKeys = new HashSet<>();
        for (List<String> group : a) {
            List<String> sorted = new ArrayList<>(group);
            Collections.sort(sorted);
            aKeys.add(sorted.toString());
        }
        Set<String> bKeys = new HashSet<>();
        for (List<String> group : b) {
            List<String> sorted = new ArrayList<>(group);
            Collections.sort(sorted);
            bKeys.add(sorted.toString());
        }
        return aKeys.equals(bKeys);
    }

    private static String formatChar(char c) {
        return c == Character.MIN_VALUE ? "<TODO>" : "'" + c + "'";
    }

    private static String formatIntArray(int[] arr) {
        if (arr == null) {
            return "null";
        }
        if (arr.length == 0) {
            return "[]";
        }

        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(arr[i]);
        }
        sb.append(']');
        return sb.toString();
    }

    private static int task15Reference(int[] nums) {
        int maxSum = nums[0];
        int currentSum = nums[0];
        for (int i = 1; i < nums.length; i++) {
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSum = Math.max(maxSum, currentSum);
        }
        return maxSum;
    }

    private static int[][] task16Reference(int[][] intervals) {
        if (intervals == null || intervals.length <= 1) return intervals;
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> merged = new ArrayList<>();
        merged.add(intervals[0]);
        for (int i = 1; i < intervals.length; i++) {
            int[] last = merged.get(merged.size() - 1);
            if (intervals[i][0] <= last[1]) {
                last[1] = Math.max(last[1], intervals[i][1]);
            } else {
                merged.add(intervals[i]);
            }
        }
        return merged.toArray(new int[0][]);
    }

    private static String format2DArray(int[][] arr) {
        if (arr == null) return "null";
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            if (i > 0) sb.append(", ");
            sb.append(formatIntArray(arr[i]));
        }
        sb.append(']');
        return sb.toString();
    }

    // =============================================
    // DYNAMIC PROGRAMMING TASKS
    // =============================================

    // DP Task A (Easy-Medium): Climbing Stairs (LeetCode #70)
    // You are climbing a staircase with n steps. Each time you can climb 1 or 2 steps.
    // How many distinct ways can you reach the top?
    //
    // Example: n=1 -> 1  (just one step)
    // Example: n=2 -> 2  (1+1 or 2)
    // Example: n=3 -> 3  (1+1+1, 1+2, 2+1)
    // Example: n=5 -> 8
    //
    // RECIPE:
    //   State:      dp[i] = number of ways to reach step i
    //   Recurrence: dp[i] = dp[i-1] + dp[i-2]  (arrive from one step back OR two steps back)
    //   Base cases: dp[0] = 1, dp[1] = 1
    //   Order:      i = 2..n
//       n    - n=1 -> got=1, expected=1 [OK]
//            - n=2 -> got=2, expected=2 [OK]
//            - n=3 -> got=4, expected=3 [FAIL]
//            - n=4 -> got=7, expected=5 [FAIL]
//    Disconnected from the target VM, address: '127.0.0.1:52549', transport: 'socket'
//            - n=5 -> got=12, expected=8 [FAIL]
//            - n=10 -> got=143, expected=89 [FAIL]
//            - n=20 -> got=17710, expected=10946 [FAIL]
    static int dpA_ClimbingStairs(int n) {
        if (n <= 1) return 1;

        int prev2 = 1;  // dp[0] = 1 way to stand at ground
        int prev1 = 1;  // dp[1] = 1 way to reach step 1

        for (int i = 2; i <= n; i++) {
            int curr = prev1 + prev2;  // dp[i] = dp[i-1] + dp[i-2]
            prev2 = prev1;             // shift window forward
            prev1 = curr;
        }

        return prev1;  // dp[n]
    }

    // DP Task B (Medium): Coin Change (LeetCode #322)
    // Given coin denominations and a target amount, return the MINIMUM number of coins needed.
    // Return -1 if it's impossible.
    //
    // Example: coins=[1,5,10], amount=12 -> 3  (10+1+1)
    // Example: coins=[2], amount=3 -> -1  (impossible)
    // Example: coins=[1], amount=0 -> 0
    //
    // RECIPE:
    //   State:      dp[i] = minimum coins to make amount i
    //   Recurrence: dp[i] = min(dp[i - coin] + 1) for each coin where coin <= i
    //   Base case:  dp[0] = 0  (zero coins for zero amount)
    //   Init:       dp[1..amount] = amount+1 (impossible sentinel)
    //   Order:      i = 1..amount
    static int dpB_CoinChange(int[] coins, int amount) {
        // Step 1: create dp array, fill with "impossible" value
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);   // amount+1 = impossible (can never need more coins than amount)

        // Step 2: base case
        dp[0] = 0;   // 0 coins needed to make amount 0

        // Step 3: for each amount from 1 to target, try every coin
        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (coin <= i) {
                    // "I use this coin (1 coin) + best solution for the remainder"
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }

        // Step 4: if dp[amount] is still "impossible", return -1
        return dp[amount] > amount ? -1 : dp[amount];
    }

    // DP Task C (Medium): Longest Increasing Subsequence (LeetCode #300)
    // Given an array, return the length of the longest strictly increasing subsequence.
    // Elements do NOT need to be adjacent (subsequence, not subarray).
    //
    // Example: [10,9,2,5,3,7,101,18] -> 4  (subsequence: 2,3,7,101 or 2,5,7,101)
    // Example: [0,1,0,3,2,3] -> 4  (0,1,2,3)
    // Example: [7,7,7,7] -> 1
    //
    // RECIPE:
    //   State:      dp[i] = length of LIS ending at index i
    //   Recurrence: dp[i] = max(dp[j] + 1) for all j < i where nums[j] < nums[i]
    //   Base case:  dp[i] = 1  (every element is a subsequence of length 1)
    //   Answer:     max of all dp[i]
    //   Order:      i = 0..n-1, inner j = 0..i-1
    static int dpC_LongestIncreasingSubsequence(int[] nums) {

        int[]dp = new int[nums.length];
        Arrays.fill(dp, 1);
        int max = 1;
        for (int i = 1; i < nums.length; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) {
                    dp[i] = Math.max(dp[j] + 1, dp[i]);
                }
            }
        }
        for (int i = 0; i < nums.length; i++) {
            max = Math.max(max, dp[i]);
        }
        return max;
    }

    // DP Check runners

    private static void runDpAChecks() {
        int[] tests = {1, 2, 3, 4, 5, 10, 20};
        int[] expected = {1, 2, 3, 5, 8, 89, 10946};
        boolean implemented = true;

        System.out.println("DP Task A checks (Climbing Stairs):");
        for (int i = 0; i < tests.length; i++) {
            int got = dpA_ClimbingStairs(tests[i]);
            if (got == Integer.MIN_VALUE) {
                implemented = false;
                System.out.printf("- n=%d -> TODO (expected: %d)%n", tests[i], expected[i]);
            } else {
                String status = got == expected[i] ? "OK" : "FAIL";
                System.out.printf("- n=%d -> got=%d, expected=%d [%s]%n", tests[i], got, expected[i], status);
            }
        }
        if (!implemented) {
            System.out.println("Implement dpA_ClimbingStairs(int n) and run again.");
        }
    }

    private static void runDpBChecks() {
        int[][] coins = {{1, 5, 10}, {2}, {1}, {1, 2, 5}, {3, 7}};
        int[] amounts = {12, 3, 0, 11, 2};
        int[] expected = {3, -1, 0, 3, -1};
        boolean implemented = true;

        System.out.println("DP Task B checks (Coin Change):");
        for (int i = 0; i < coins.length; i++) {
            int got = dpB_CoinChange(coins[i], amounts[i]);
            if (got == Integer.MIN_VALUE) {
                implemented = false;
                System.out.printf("- coins=%s, amount=%d -> TODO (expected: %d)%n",
                        formatIntArray(coins[i]), amounts[i], expected[i]);
            } else {
                String status = got == expected[i] ? "OK" : "FAIL";
                System.out.printf("- coins=%s, amount=%d -> got=%d, expected=%d [%s]%n",
                        formatIntArray(coins[i]), amounts[i], got, expected[i], status);
            }
        }
        if (!implemented) {
            System.out.println("Implement dpB_CoinChange(int[] coins, int amount) and run again.");
        }
    }

    private static void runDpCChecks() {
        int[][] tests = {
                {10, 9, 2, 5, 3, 7, 101, 18},
                {0, 1, 0, 3, 2, 3},
                {7, 7, 7, 7},
                {1},
                {3, 1, 4, 1, 5, 9, 2, 6}
        };
        int[] expected = {4, 4, 1, 1, 4};
        boolean implemented = true;

        System.out.println("DP Task C checks (Longest Increasing Subsequence):");
        for (int i = 0; i < tests.length; i++) {
            int got = dpC_LongestIncreasingSubsequence(tests[i]);
            if (got == Integer.MIN_VALUE) {
                implemented = false;
                System.out.printf("- nums=%s -> TODO (expected: %d)%n",
                        formatIntArray(tests[i]), expected[i]);
            } else {
                String status = got == expected[i] ? "OK" : "FAIL";
                System.out.printf("- nums=%s -> got=%d, expected=%d [%s]%n",
                        formatIntArray(tests[i]), got, expected[i], status);
            }
        }
        if (!implemented) {
            System.out.println("Implement dpC_LongestIncreasingSubsequence(int[] nums) and run again.");
        }
    }

    // DP Reference solutions

    private static int dpAReference(int n) {
        if (n <= 1) return 1;
        int prev2 = 1, prev1 = 1;
        for (int i = 2; i <= n; i++) {
            int curr = prev1 + prev2;
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }

    private static int dpBReference(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;
        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (coin <= i) {
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }

    private static int dpCReference(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        int[] dp = new int[nums.length];
        Arrays.fill(dp, 1);
        int maxLen = 1;
        for (int i = 1; i < nums.length; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            maxLen = Math.max(maxLen, dp[i]);
        }
        return maxLen;
    }
}
