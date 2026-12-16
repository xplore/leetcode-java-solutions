package io.github.xplore.leetcode.p0982;

import java.util.*;
import java.math.*;

public class Solution {
    public int countTriplets(int[] nums) {
        int[] cnt = new int[1 << 16];
        for (int a : nums) {
            for (int b : nums) cnt[a & b]++;
        }
        int res = 0;
        for (int c : nums) {
            int comp = ~c & 0xFFFF;
            int sub = comp;
            while (true) {
                res += cnt[sub];
                if (sub == 0) break;
                sub = (sub - 1) & comp;
            }
        }
        return res;
    }
}
