package io.github.xplore.leetcode.p0805;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    public boolean splitArraySameAverage(int[] nums) {
        int n = nums.length;
        if (n < 2) return false;
        int total = 0;
        for (int x : nums) total += x;
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = nums[i] * n - total;
        int la = n / 2, lb = n - la;
        int[] left = Arrays.copyOfRange(a, 0, la);
        int[] right = Arrays.copyOfRange(a, la, n);
        int[] ls = sums(left);
        int[] rs = sums(right);
        int fullL = (1 << la) - 1;
        HashSet<Integer> set = new HashSet<>();
        for (int mask = 1; mask < fullL; mask++) {
            if (ls[mask] == 0) return true;
            set.add(ls[mask]);
        }
        if (la >= 1 && ls[fullL] == 0 && lb >= 1) return true;
        int fullR = (1 << lb) - 1;
        for (int mask = 1; mask <= fullR; mask++) {
            if (rs[mask] == 0) return true;
            if (set.contains(-rs[mask])) return true;
        }
        return false;
    }

    private int[] sums(int[] v) {
        int[] s = new int[1 << v.length];
        for (int mask = 1; mask < s.length; mask++) {
            int low = Integer.numberOfTrailingZeros(mask);
            s[mask] = s[mask & (mask - 1)] + v[low];
        }
        return s;
    }
}
