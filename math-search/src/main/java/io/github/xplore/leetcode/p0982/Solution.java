package io.github.xplore.leetcode.p0982;

import java.util.*;
import java.math.*;

// Approach: count every pair AND-value, then for each number add the count of pair values that are a submask of its complement.
// Time: O(n^2 + n * 2^16), Space: O(2^16).
public class Solution {
    public int countTriplets(int[] nums) {
        int[] cnt = new int[1 << 16];
        for (int num : nums) {
            // Count the AND of every pair.
            for (int second : nums) cnt[num & second]++;
        }
        int res = 0;
        for (int num : nums) {
            // Enumerate the submasks of ~num: those AND to zero with num.
            int comp = ~num & 0xFFFF;
            int sub = comp;
            while (true) {
                res += cnt[sub];
                if (sub == 0) break;
                // Next submask.
                sub = (sub - 1) & comp;
            }
        }
        return res;
    }
}
