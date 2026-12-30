package io.github.xplore.leetcode.p1703;

import java.util.*;
import java.math.*;

// Approach: Collect positions of ones, subtract their rank so consecutive targets become equal values,
// then for each window of k ones the cost is the sum of distances to the median (via prefix sums).
// Time: O(n), Space: O(n)
public class Solution {
    public int minMoves(int[] nums, int k) {
        int windowSize = k;
        int length = nums.length;

        // Count the ones so the arrays can be sized exactly.
        int oneCount = 0;
        for (int position = 0; position < length; position++) {
            if (nums[position] == 1) {
                oneCount++;
            }
        }

        // prefixSums[index] = sum of the first index adjusted positions (position minus rank).
        long[] prefixSums = new long[oneCount + 1];
        int rank = 0;
        for (int position = 0; position < length; position++) {
            if (nums[position] == 1) {
                prefixSums[rank + 1] = prefixSums[rank] + (position - rank);
                rank++;
            }
        }

        // Slide a window of windowSize ones and cost it around the median.
        int halfSize = windowSize / 2;
        long bestCost = Long.MAX_VALUE;
        for (int windowStart = 0; windowStart + windowSize <= oneCount; windowStart++) {
            int medianIndex = windowStart + halfSize;
            // Median of adjusted positions in the window.
            long medianValue = prefixSums[medianIndex + 1] - prefixSums[medianIndex];
            // Left part: elements before the median; right part: elements after it.
            long leftCount = medianIndex - windowStart;
            long leftSum = prefixSums[medianIndex] - prefixSums[windowStart];
            long rightCount = windowStart + windowSize - 1 - medianIndex;
            long rightSum = prefixSums[windowStart + windowSize] - prefixSums[medianIndex + 1];
            long cost = medianValue * leftCount - leftSum + rightSum - medianValue * rightCount;
            if (cost < bestCost) {
                bestCost = cost;
            }
        }

        // Final answer: the cheapest window.
        return (int) bestCost;
    }
}
