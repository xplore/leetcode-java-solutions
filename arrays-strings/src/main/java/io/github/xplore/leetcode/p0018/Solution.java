package io.github.xplore.leetcode.p0018;

import java.util.*;
import java.math.*;

// Approach: sort, fix the first two numbers, then use two pointers for the last two.
// Duplicates are skipped at every level so each quadruplet appears once; quick bounds checks prune hopeless branches.
// Time: O(n^3), Space: O(1) extra.
import java.util.*;
public class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        int numsLength = nums.length;
        // First number of the quadruplet.
        for (int index = 0; index < numsLength - 3; index++) {
            // Skip duplicate first numbers.
            if (index > 0 && nums[index] == nums[index - 1]) continue;
            // Smallest possible sum is already too big: no later first number can work.
            if ((long) nums[index] + nums[index + 1] + nums[index + 2] + nums[index + 3] > target) break;
            // Largest possible sum is still too small: try the next first number.
            if ((long) nums[index] + nums[numsLength - 1] + nums[numsLength - 2] + nums[numsLength - 3] < target) continue;
            // Second number of the quadruplet.
            for (int innerIndex = index + 1; innerIndex < numsLength - 2; innerIndex++) {
                if (innerIndex > index + 1 && nums[innerIndex] == nums[innerIndex - 1]) continue;
                // Two pointers for the third and fourth numbers (long avoids overflow).
                int left = innerIndex + 1, right = numsLength - 1;
                while (left < right) {
                    long sum = (long) nums[index] + nums[innerIndex] + nums[left] + nums[right];
                    if (sum < target) left++;
                    else if (sum > target) right--;
                    else {
                        // Found a quadruplet; record it.
                        result.add(Arrays.asList(nums[index], nums[innerIndex], nums[left], nums[right]));
                        // Skip over duplicate values on both pointers.
                        int low = nums[left], high = nums[right];
                        while (left < right && nums[left] == low) left++;
                        while (left < right && nums[right] == high) right--;
                    }
                }
            }
        }
        return result;
    }
}
