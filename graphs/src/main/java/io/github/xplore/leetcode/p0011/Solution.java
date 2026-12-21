package io.github.xplore.leetcode.p0011;

import java.util.*;
import java.math.*;

// Approach: two pointers moving inwards.
// The area is limited by the shorter line, so we always move the pointer at the shorter line - moving the taller one can never increase the area.
// Time: O(n), Space: O(1).
public class Solution {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int best = 0;
        // Shrink the window from both ends.
        while (left < right) {
            // Area = width * height of the shorter line.
            int area = (right - left) * Math.min(height[left], height[right]);
            best = Math.max(best, area);
            // Move the pointer at the shorter line, hoping to find a taller one.
            if (height[left] <= height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return best;
    }
}
