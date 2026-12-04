package io.github.xplore.leetcode.p0084;

import java.util.*;
import java.math.*;

public class Solution {
    public int largestRectangleArea(int[] heights) {
        int[] stack = new int[heights.length];
        int size = 0, best = 0;
        for (int i = 0; i <= heights.length; i++) {
            int height = i == heights.length ? 0 : heights[i];
            while (size > 0 && heights[stack[size - 1]] >= height) {
                int removed = heights[stack[--size]];
                int left = size == 0 ? -1 : stack[size - 1];
                best = Math.max(best, removed * (i - left - 1));
            }
            if (i < heights.length) stack[size++] = i;
        }
        return best;
    }
}
