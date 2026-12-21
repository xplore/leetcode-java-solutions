package io.github.xplore.leetcode.p0805;

import java.util.*;
import java.math.*;

// Approach: meet in the middle. After subtracting the average from each element, we need a non-empty proper subset summing to 0;
// compute subset sums of each half and check whether a left sum cancels a right sum.
// Time: O(2^(n/2)), Space: O(2^(n/2)).
import java.util.*;

public class Solution {
    public boolean splitArraySameAverage(int[] nums) {
        int numsLength = nums.length;
        if (numsLength < 2) return false;
        int total = 0;
        for (int num : nums) total += num;
        int[] firstValues = new int[numsLength];
        // Scale values so that the average becomes 0.
        for (int numsIndex = 0; numsIndex < numsLength; numsIndex++) firstValues[numsIndex] = nums[numsIndex] * numsLength - total;
        // Split into two halves.
        int leftHalfSize = numsLength / 2, rightHalfSize = numsLength - leftHalfSize;
        int[] left = Arrays.copyOfRange(firstValues, 0, leftHalfSize);
        int[] right = Arrays.copyOfRange(firstValues, leftHalfSize, numsLength);
        int[] leftSums = sums(left);
        int[] rightSums = sums(right);
        int fullL = (1 << leftHalfSize) - 1;
        HashSet<Integer> set = new HashSet<>();
        // Left-only subsets (excluding the full left half).
        for (int mask = 1; mask < fullL; mask++) {
            if (leftSums[mask] == 0) return true;
            set.add(leftSums[mask]);
        }
        // The full left half with an empty right is allowed only if the right half is non-empty.
        if (leftHalfSize >= 1 && leftSums[fullL] == 0 && rightHalfSize >= 1) return true;
        int fullR = (1 << rightHalfSize) - 1;
        // Combine with right subsets.
        for (int mask = 1; mask <= fullR; mask++) {
            if (rightSums[mask] == 0) return true;
            if (set.contains(-rightSums[mask])) return true;
        }
        return false;
    }

    private int[] sums(int[] values) {
        int[] otherValues = new int[1 << values.length];
        for (int mask = 1; mask < otherValues.length; mask++) {
            int low = Integer.numberOfTrailingZeros(mask);
            otherValues[mask] = otherValues[mask & (mask - 1)] + values[low];
        }
        return otherValues;
    }
}
