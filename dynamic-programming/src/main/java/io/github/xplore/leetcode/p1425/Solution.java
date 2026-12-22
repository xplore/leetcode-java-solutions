package io.github.xplore.leetcode.p1425;

import java.util.*;
import java.math.*;

// Approach: bestSum[index] is the best subsequence sum ending at index; it equals nums[index] plus the best positive earlier sum within k steps.
// A monotonic deque of indices (decreasing bestSum) gives the window maximum in O(1).
// Time: O(n), Space: O(n)
public class Solution {
    public int constrainedSubsetSum(int[] nums, int k) {
        int numberCount = nums.length;
        int windowSize = k;
        int[] bestSum = new int[numberCount];
        // Array-based deque of indices
        int[] dequeIndices = new int[numberCount];
        int dequeHead = 0;
        int dequeTail = 0;
        int answer = Integer.MIN_VALUE;

        for (int index = 0; index < numberCount; index++) {
            // Drop indices that fell out of the window
            while (dequeHead < dequeTail && dequeIndices[dequeHead] < index - windowSize) {
                dequeHead++;
            }
            // Extend the best earlier subsequence only if it helps
            int bestPrevious = dequeHead < dequeTail ? Math.max(0, bestSum[dequeIndices[dequeHead]]) : 0;
            bestSum[index] = nums[index] + bestPrevious;
            answer = Math.max(answer, bestSum[index]);

            // Keep the deque decreasing by value
            while (dequeHead < dequeTail && bestSum[dequeIndices[dequeTail - 1]] <= bestSum[index]) {
                dequeTail--;
            }
            dequeIndices[dequeTail++] = index;
        }
        return answer;
    }
}
