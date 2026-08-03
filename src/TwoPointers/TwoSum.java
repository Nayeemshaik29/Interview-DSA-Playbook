/*
=========================================================
Problem: Two Sum
=========================================================

Problem:
Given an array of integers and a target value,
return the indices of the two numbers such that
they add up to the target.

Example:
Input  : nums = [2,7,11,15], target = 9
Output : [0,1]

---------------------------------------------------------
Approach 1: Brute Force
---------------------------------------------------------
Idea:
1. Check every possible pair.
2. If pair sum equals target,
   return their indices.

Time Complexity : O(n²)
Space Complexity: O(1)

---------------------------------------------------------
Approach 2: Better (HashMap)
---------------------------------------------------------
Idea:
1. Store (value, index) in a HashMap.
2. For every element, calculate
   complement = target - current.
3. If complement exists, return indices.

Time Complexity : O(n)
Space Complexity: O(n)

---------------------------------------------------------
Approach 3: Optimal (Two Pointers)
---------------------------------------------------------
Idea:
1. Works ONLY for a sorted array.
2. Keep one pointer at the start
   and another at the end.
3. Compare current sum with target.
4. Move pointers accordingly.

Time Complexity : O(n)
Space Complexity: O(1)

NOTE:
The Two Pointer approach is valid only if the
array is sorted. For an unsorted array, the
HashMap solution is the optimal approach.

=========================================================
*/

package TwoPointers;

import java.util.HashMap;

public class TwoSum {

    // ---------------- Brute Force ----------------
    // TC: O(n²) | SC: O(1)
    public static int[] BrutetwoSum(int[] nums, int target) {

        for (int i = 0; i < nums.length; i++) {

            for (int j = i + 1; j < nums.length; j++) {

                // Pair found
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }

        return new int[]{-1, -1};
    }

    // ---------------- Better (HashMap) ----------------
    // TC: O(n) | SC: O(n)
    public static int[] BettertwoSum(int[] nums, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            int comp = target - nums[i];

            // Complement already exists
            if (map.containsKey(comp)) {
                return new int[]{map.get(comp), i};
            }

            // Store current element
            map.put(nums[i], i);
        }

        return new int[]{-1, -1};
    }

    // ---------------- Optimal (Sorted Array Only) ----------------
    // TC: O(n) | SC: O(1)
    public static int[] OptimaltwoSum(int[] nums, int target) {

        int i = 0;
        int j = nums.length - 1;

        while (i < j) {

            int sum = nums[i] + nums[j];

            if (sum == target) {
                return new int[]{i, j};
            } else if (sum < target) {
                i++;
            } else {
                j--;
            }
        }

        return new int[]{-1, -1};
    }

    public static void main(String[] args) {

        int[] nums = {2, 7, 11, 15};
        int target = 9;

        int[] brute = BrutetwoSum(nums, target);
        int[] better = BettertwoSum(nums, target);
        int[] optimal = OptimaltwoSum(nums, target);

        System.out.println("Brute   : " + brute[0] + " " + brute[1]);
        System.out.println("Better  : " + better[0] + " " + better[1]);
        System.out.println("Optimal : " + optimal[0] + " " + optimal[1]);
    }
}
