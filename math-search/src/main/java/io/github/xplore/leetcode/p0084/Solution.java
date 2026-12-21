package io.github.xplore.leetcode.p0084;

import java.util.*;
import java.math.*;

// Approach: monotonic stack of indices with increasing heights.
// When a bar is lower than the stack top, the top bar's rectangle ends here; its left edge is the previous index on the stack.
// A sentinel height 0 after the last bar flushes the stack.
// Time: O(n), Space: O(n).
public class Solution {
    public int largestRectangleArea(int[] heights) {
        int[] stack = new int[heights.length];
        int size = 0, best = 0;
        for (int heightIndex = 0; heightIndex <= heights.length; heightIndex++) {
            // Use height 0 as a sentinel after the last bar to empty the stack.
            int height = heightIndex == heights.length ? 0 : heights[heightIndex];
            // Pop every taller bar and compute the largest rectangle using that bar as the height.
            while (size > 0 && heights[stack[size - 1]] >= height) {
                int removed = heights[stack[--size]];
                // Left boundary = index below it on the stack (or -1).
                int left = size == 0 ? -1 : stack[size - 1];
                best = Math.max(best, removed * (heightIndex - left - 1));
            }
            // Push the current bar.
            if (heightIndex < heights.length) stack[size++] = heightIndex;
        }
        return best;
    }
}
