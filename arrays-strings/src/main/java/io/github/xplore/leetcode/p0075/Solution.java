package io.github.xplore.leetcode.p0075;

import java.util.*;
import java.math.*;

// Approach: Dutch national flag (three-way partition) with three pointers.
// Zeros are swapped to the front, twos to the back, ones stay in the middle.
// Time: O(n), Space: O(1).
public class Solution {
    public void sortColors(int[] nums) {
        // low = next slot for 0, high = next slot for 2, current = scanning position.
        int low = 0, current = 0, high = nums.length - 1;
        while (current <= high) {
            // Zero: move it to the front section.
            if (nums[current] == 0) {
                nums[current++] = nums[low];
                nums[low++] = 0;
            // Two: move it to the back (do not advance 'current': the swapped-in value is unchecked).
            } else if (nums[current] == 2) {
                nums[current] = nums[high];
                nums[high--] = 2;
            } else current++;
        }
    }
}
