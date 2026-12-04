package io.github.xplore.leetcode.p0004;

import java.util.*;
import java.math.*;

public class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }
        int total = nums1.length + nums2.length;
        int leftSize = (total + 1) / 2;
        int low = 0;
        int high = nums1.length;
        while (low <= high) {
            int i = low + (high - low) / 2;
            int j = leftSize - i;
            int left1 = i == 0 ? Integer.MIN_VALUE : nums1[i - 1];
            int right1 = i == nums1.length ? Integer.MAX_VALUE : nums1[i];
            int left2 = j == 0 ? Integer.MIN_VALUE : nums2[j - 1];
            int right2 = j == nums2.length ? Integer.MAX_VALUE : nums2[j];
            if (left1 > right2) {
                high = i - 1;
            } else if (left2 > right1) {
                low = i + 1;
            } else {
                int leftMax = Math.max(left1, left2);
                if (total % 2 == 1) {
                    return leftMax;
                }
                return (leftMax + (long) Math.min(right1, right2)) / 2.0;
            }
        }
        throw new IllegalArgumentException("Arrays must be sorted");
    }
}
