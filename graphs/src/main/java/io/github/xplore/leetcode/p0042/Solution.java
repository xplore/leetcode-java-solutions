package io.github.xplore.leetcode.p0042;

import java.util.*;
import java.math.*;

// Approach: two pointers with running maxima.
// The water above a bar is limited by the smaller of the highest bars on its left and right,
// so we always advance from the side whose maximum is smaller.
// Time: O(n), Space: O(1).
public class Solution {
    public int trap(int[] height) {
        int left = 0, right = height.length - 1;
        int leftMax = 0, rightMax = 0, water = 0;
        // Process from whichever side currently has the lower wall.
        while (left <= right) {
            if (leftMax <= rightMax) {
                // Left wall is the limiting side: water at this bar = leftMax - height.
                leftMax = Math.max(leftMax, height[left]);
                water += leftMax - height[left++];
            } else {
                // Right wall is the limiting side.
                rightMax = Math.max(rightMax, height[right]);
                water += rightMax - height[right--];
            }
        }
        return water;
    }
}
