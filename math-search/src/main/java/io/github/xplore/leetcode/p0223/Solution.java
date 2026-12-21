package io.github.xplore.leetcode.p0223;

import java.util.*;
import java.math.*;

// Approach: area of the two rectangles minus the area of their overlap (zero if they do not intersect).
// Time: O(1), Space: O(1).
public class Solution {
    public int computeArea(int ax1, int ay1, int ax2, int ay2, int bx1, int by1, int bx2, int by2) {
        long first = (long) (ax2 - ax1) * (ay2 - ay1);
        long second = (long) (bx2 - bx1) * (by2 - by1);
        // Overlap width and height (clamped at 0).
        long width = Math.max(0, Math.min(ax2, bx2) - Math.max(ax1, bx1));
        long height = Math.max(0, Math.min(ay2, by2) - Math.max(ay1, by1));
        return (int) (first + second - width * height);
    }
}
