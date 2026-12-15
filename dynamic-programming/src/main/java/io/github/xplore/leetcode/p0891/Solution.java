package io.github.xplore.leetcode.p0891;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    public int sumSubseqWidths(int[] nums) {
        final long MOD = 1_000_000_007L;
        Arrays.sort(nums);
        int n = nums.length;
        long pow = 1, res = 0;
        for (int i = 0; i < n; i++) {
            res = (res + (long) nums[i] % MOD * pow) % MOD;
            res = (res - (long) nums[n - 1 - i] % MOD * pow % MOD + MOD) % MOD;
            pow = pow * 2 % MOD;
        }
        return (int) res;
    }
}
