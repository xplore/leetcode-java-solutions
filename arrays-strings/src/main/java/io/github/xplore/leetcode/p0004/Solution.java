package io.github.xplore.leetcode.p0004;

import java.util.*;
import java.math.*;

// Approach: binary search for the correct partition of the shorter array.
// We split both arrays so the left halves hold half of all elements and every left value <= every right value;
// the median is then read from the four values around the split.
// Time: O(log(min(m, n))), Space: O(1).
public class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // Always binary search on the shorter array so the search range is smaller.
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }
        int total = nums1.length + nums2.length;
        // Number of elements that must be in the combined left half.
        int leftSize = (total + 1) / 2;
        int low = 0;
        int high = nums1.length;
        while (low <= high) {
            // index = elements taken from nums1 for the left half, innerIndex = elements taken from nums2.
            int index = low + (high - low) / 2;
            int innerIndex = leftSize - index;
            // Neighbours around the split; sentinels stand in for 'nothing on that side'.
            int left1 = index == 0 ? Integer.MIN_VALUE : nums1[index - 1];
            int right1 = index == nums1.length ? Integer.MAX_VALUE : nums1[index];
            int left2 = innerIndex == 0 ? Integer.MIN_VALUE : nums2[innerIndex - 1];
            int right2 = innerIndex == nums2.length ? Integer.MAX_VALUE : nums2[innerIndex];
            // nums1's left side is too large: move the split left.
            if (left1 > right2) {
                high = index - 1;
            // nums2's left side is too large: move the split right.
            } else if (left2 > right1) {
                low = index + 1;
            // Correct partition found.
            } else {
                int leftMax = Math.max(left1, left2);
                // Odd total: the median is the largest value of the left half.
                if (total % 2 == 1) {
                    return leftMax;
                }
                // Even total: average the largest left value and the smallest right value.
                return (leftMax + (long) Math.min(right1, right2)) / 2.0;
            }
        }
        throw new IllegalArgumentException("Arrays must be sorted");
    }
}
