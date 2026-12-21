package io.github.xplore.leetcode.p0167;

import java.util.*;
import java.math.*;

// Approach: two pointers from both ends of the sorted array.
// Time: O(n), Space: O(1).
public class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0, right = numbers.length - 1;
        while (left < right) {
            // Sum too small: move left up; too large: move right down.
            int sum = numbers[left] + numbers[right];
            if (sum == target) return new int[]{left + 1, right + 1};
            if (sum < target) left++;
            else right--;
        }
        return new int[0];
    }
}
