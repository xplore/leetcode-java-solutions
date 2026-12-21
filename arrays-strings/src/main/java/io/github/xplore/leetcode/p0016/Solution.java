package io.github.xplore.leetcode.p0016;

import java.util.*;
import java.math.*;

// Approach: sort, then fix one number and use two pointers for the other two.
// We keep the sum closest to the target and stop immediately on an exact match.
// Time: O(n^2), Space: O(1) extra (besides sorting).
import java.util.Arrays;
public class Solution {
    public int threeSumClosest(int[] nums, int target) {
        // Sorting enables the two-pointer scan.
        Arrays.sort(nums);
        int best = nums[0] + nums[1] + nums[2];
        for (int index = 0; index < nums.length - 2; index++) {
            // Skip duplicate first numbers.
            if (index > 0 && nums[index] == nums[index - 1]) continue;
            // Two pointers over the remaining sorted range.
            int left = index + 1, right = nums.length - 1;
            while (left < right) {
                int sum = nums[index] + nums[left] + nums[right];
                // Keep the sum closest to the target (long avoids overflow).
                if (Math.abs((long) sum - target) < Math.abs((long) best - target)) best = sum;
                if (sum == target) return sum;
                // Sum too small: move the left pointer up; otherwise move the right pointer down.
                if (sum < target) left++;
                else right--;
            }
        }
        return best;
    }
}
