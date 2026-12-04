package io.github.xplore.leetcode.p0321;

import java.util.*;
import java.math.*;

public class Solution {
    public int[] maxNumber(int[] nums1, int[] nums2, int k) {
        int[] best = new int[k];
        for (int take = Math.max(0, k - nums2.length); take <= Math.min(k, nums1.length); take++) {
            int[] first = select(nums1, take), second = select(nums2, k - take);
            int[] candidate = new int[k];
            int i = 0, j = 0;
            for (int p = 0; p < k; p++) {
                candidate[p] = greater(first, i, second, j) ? first[i++] : second[j++];
            }
            if (greater(candidate, 0, best, 0)) best = candidate;
        }
        return best;
    }
    private int[] select(int[] nums, int length) {
        int[] result = new int[length];
        int size = 0, discard = nums.length - length;
        for (int value : nums) {
            while (size > 0 && discard > 0 && result[size - 1] < value) {
                size--;
                discard--;
            }
            if (size < length) result[size++] = value;
            else discard--;
        }
        return result;
    }
    private boolean greater(int[] a, int i, int[] b, int j) {
        while (i < a.length && j < b.length && a[i] == b[j]) {
            i++;
            j++;
        }
        return j == b.length || (i < a.length && a[i] > b[j]);
    }
}
