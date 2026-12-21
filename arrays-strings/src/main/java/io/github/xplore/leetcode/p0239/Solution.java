package io.github.xplore.leetcode.p0239;

import java.util.*;
import java.math.*;

// Approach: monotonic deque (circular array) of indices with decreasing values; the front is the window maximum.
// Time: O(n), Space: O(k).
public class Solution {
    public int[] maxSlidingWindow(int[] nums, int windowSize) {
        int[] result = new int[nums.length - windowSize + 1];
        int[] queue = new int[windowSize];
        int head = 0, size = 0;
        for (int numIndex = 0; numIndex < nums.length; numIndex++) {
            // Drop the front index if it left the window.
            if (size > 0 && queue[head] <= numIndex - windowSize) {
                head = (head + 1) % windowSize;
                size--;
            }
            // Drop smaller values from the back; they can never be a maximum again.
            while (size > 0 && nums[queue[(head + size - 1) % windowSize]] <= nums[numIndex]) size--;
            queue[(head + size) % windowSize] = numIndex;
            size++;
            // Window is full: the front holds the maximum.
            if (numIndex >= windowSize - 1) result[numIndex - windowSize + 1] = nums[queue[head]];
        }
        return result;
    }
}
