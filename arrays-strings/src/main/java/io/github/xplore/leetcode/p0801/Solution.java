package io.github.xplore.leetcode.p0801;

import java.util.*;
import java.math.*;

// Approach: DP with two states per position: 'keep' (no swap here) and 'swap' (swap here); transitions depend on which neighbours stay increasing.
// Time: O(n), Space: O(1).
public class Solution {
    public int minSwap(int[] nums1, int[] nums2) {
        int keep = 0, swap = 1;
        int INF = Integer.MAX_VALUE / 2;
        for (int nums1Index = 1; nums1Index < nums1.length; nums1Index++) {
            int nextKeep = INF, nextSwap = INF;
            // Both sequences increase without crossing: same decision as the previous index.
            if (nums1[nums1Index] > nums1[nums1Index - 1] && nums2[nums1Index] > nums2[nums1Index - 1]) {
                nextKeep = keep;
                nextSwap = swap + 1;
            }
            // Increasing after crossing: the previous decision must be opposite.
            if (nums1[nums1Index] > nums2[nums1Index - 1] && nums2[nums1Index] > nums1[nums1Index - 1]) {
                nextKeep = Math.min(nextKeep, swap);
                nextSwap = Math.min(nextSwap, keep + 1);
            }
            keep = nextKeep;
            swap = nextSwap;
        }
        return Math.min(keep, swap);
    }
}
