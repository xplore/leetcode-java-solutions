package io.github.xplore.leetcode.p1521;

import java.util.*;
import java.math.*;

// Approach: The bitwise AND of subarrays ending at a position can take only about 30 distinct values, because each AND only clears bits.
// Keep that small list of distinct values for the current end index and compare each against the target.
// Time: O(n * log(maxValue)), Space: O(log(maxValue))
public class Solution {
    public int closestToTarget(int[] arr, int target) {
        int bestDifference = Integer.MAX_VALUE;
        // Distinct AND values of subarrays ending at the current index (at most 32 entries)
        int[] andValues = new int[32];
        int valueCount = 0;

        for (int number : arr) {
            // Extend every previous subarray by the current number, dropping duplicates (equal values are adjacent)
            int newCount = 0;
            for (int valueIndex = 0; valueIndex < valueCount; valueIndex++) {
                int extendedValue = andValues[valueIndex] & number;
                if (newCount == 0 || andValues[newCount - 1] != extendedValue) {
                    andValues[newCount++] = extendedValue;
                }
            }
            // The subarray made of just the current number
            if (newCount == 0 || andValues[newCount - 1] != number) {
                andValues[newCount++] = number;
            }
            valueCount = newCount;

            // Update the best distance to the target with every candidate value
            for (int valueIndex = 0; valueIndex < valueCount; valueIndex++) {
                bestDifference = Math.min(bestDifference, Math.abs(andValues[valueIndex] - target));
            }
        }
        return bestDifference;
    }
}
