package io.github.xplore.leetcode.p0801;

import java.util.*;
import java.math.*;

public class Solution {
    public int minSwap(int[] nums1, int[] nums2) {
        int keep = 0, swap = 1;
        int INF = Integer.MAX_VALUE / 2;
        for (int i = 1; i < nums1.length; i++) {
            int nk = INF, ns = INF;
            if (nums1[i] > nums1[i - 1] && nums2[i] > nums2[i - 1]) {
                nk = keep;
                ns = swap + 1;
            }
            if (nums1[i] > nums2[i - 1] && nums2[i] > nums1[i - 1]) {
                nk = Math.min(nk, swap);
                ns = Math.min(ns, keep + 1);
            }
            keep = nk;
            swap = ns;
        }
        return Math.min(keep, swap);
    }
}
