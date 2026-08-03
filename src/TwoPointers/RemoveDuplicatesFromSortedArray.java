/*
=========================================================
Problem: Remove Duplicates from Sorted Array
=========================================================

Problem:
Given a sorted array, remove duplicates in-place such that
each unique element appears only once.
Return the number of unique elements.

Example:
Input  : [1,1,2,2,3]
Output : 3
Array  : [1,2,3,_,_]

---------------------------------------------------------
Approach 1: Brute Force (HashSet)
---------------------------------------------------------
Idea:
1. Store all elements in a HashSet.
2. HashSet removes duplicates.
3. Copy unique elements back into the array.

Time Complexity : O(n)
Space Complexity: O(n)

---------------------------------------------------------
Approach 2: Better (Extra Array)
---------------------------------------------------------
Idea:
1. Create a temporary array.
2. Copy only unique elements.
3. Copy temp array back to original.

Time Complexity : O(n)
Space Complexity: O(n)

---------------------------------------------------------
Approach 3: Optimal (Two Pointers)
---------------------------------------------------------
Idea:
1. officer -> Last unique element.
2. cm      -> Scans the array.
3. If current element is unique,
   place it after officer.
4. Return total unique elements.

Time Complexity : O(n)
Space Complexity: O(1)

*/

class Solution {

    public int removeDuplicates(int[] nums) {

        int n = nums.length;

        // officer -> points to last unique element
        int officer = 0;

        // res -> number of unique elements
        int res = 1;

        // cm -> scans the array
        int cm = 1;

        while (cm < n) {

            // Duplicate element -> Skip
            if (nums[cm] == nums[cm - 1]) {
                cm++;
                continue;
            }

            // Unique element found
            nums[officer + 1] = nums[cm];

            // Move officer
            officer++;

            // Increase unique count
            res++;

            // Move scanner
            cm++;
        }

        return res;
    }
}
