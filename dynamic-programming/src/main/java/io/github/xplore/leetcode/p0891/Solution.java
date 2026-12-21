package io.github.xplore.leetcode.p0891;

import java.util.*;
import java.math.*;

// Approach: after sorting, nums[i] is the maximum of 2^i subsequences and the minimum of 2^(n-1-i) subsequences, so the sum of widths is sum(nums[i] * 2^i - nums[n-1-i] * 2^i).
// Time: O(n log n), Space: O(1).
import java.util.*;

public class Solution {
    public int sumSubseqWidths(int[] nums) {
        final long MOD = 1_000_000_007L;
        Arrays.sort(nums);
        int numsLength = nums.length;
        long pow = 1, res = 0;
        for (int numsIndex = 0; numsIndex < numsLength; numsIndex++) {
            // nums[i] as maximum, nums[n-1-i] as minimum, each weighted by 2^i.
            res = (res + (long) nums[numsIndex] % MOD * pow) % MOD;
            res = (res - (long) nums[numsLength - 1 - numsIndex] % MOD * pow % MOD + MOD) % MOD;
            pow = pow * 2 % MOD;
        }
        return (int) res;
    }
}
