package io.github.xplore.leetcode.p1537;

import java.util.*;
import java.math.*;

// Approach: Walk both sorted arrays with two pointers, accumulating separate running sums for each array.
// Whenever the same value appears in both arrays, the path can switch, so both sums become the larger of the two plus that value.
// Time: O(n + m), Space: O(1)
public class Solution {
    public int maxSum(int[] nums1, int[] nums2) {
        long modulus = 1_000_000_007L;
        int firstLength = nums1.length;
        int secondLength = nums2.length;
        int firstIndex = 0;
        int secondIndex = 0;
        // Best path sums so far when currently walking on each array
        long firstPathSum = 0;
        long secondPathSum = 0;

        // Advance the pointer at the smaller value, or merge paths at a common value
        while (firstIndex < firstLength && secondIndex < secondLength) {
            if (nums1[firstIndex] < nums2[secondIndex]) {
                firstPathSum += nums1[firstIndex++];
            } else if (nums1[firstIndex] > nums2[secondIndex]) {
                secondPathSum += nums2[secondIndex++];
            } else {
                // Common value: both paths meet, keep the better one and add the shared value once
                long mergedSum = Math.max(firstPathSum, secondPathSum) + nums1[firstIndex];
                firstPathSum = mergedSum;
                secondPathSum = mergedSum;
                firstIndex++;
                secondIndex++;
            }
        }

        // Add the leftover tail of whichever array is not finished
        while (firstIndex < firstLength) {
            firstPathSum += nums1[firstIndex++];
        }
        while (secondIndex < secondLength) {
            secondPathSum += nums2[secondIndex++];
        }
        // Only the final answer needs the modulus, since comparisons above use exact sums
        return (int) (Math.max(firstPathSum, secondPathSum) % modulus);
    }
}
