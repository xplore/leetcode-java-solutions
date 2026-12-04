package io.github.xplore.leetcode.p0075;

import java.util.*;
import java.math.*;

public class Solution {
    public void sortColors(int[] nums) {
        int low = 0, current = 0, high = nums.length - 1;
        while (current <= high) {
            if (nums[current] == 0) {
                nums[current++] = nums[low];
                nums[low++] = 0;
            } else if (nums[current] == 2) {
                nums[current] = nums[high];
                nums[high--] = 2;
            } else current++;
        }
    }
}
