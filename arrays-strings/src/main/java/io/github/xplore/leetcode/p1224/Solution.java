package io.github.xplore.leetcode.p1224;

import java.util.*;
import java.math.*;

public class Solution {
    public int maxEqualFreq(int[] nums) {
        int n = nums.length;
        int[] cnt = new int[100001];
        int[] freq = new int[n + 2];
        int maxF = 0, res = 0;
        for (int i = 0; i < n; i++) {
            int v = nums[i];
            if (cnt[v] > 0) freq[cnt[v]]--;
            cnt[v]++;
            freq[cnt[v]]++;
            if (cnt[v] > maxF) maxF = cnt[v];
            if (maxF == 1
                    || maxF * freq[maxF] == i
                    || (maxF - 1) * (freq[maxF - 1] + 1) == i && freq[maxF] == 1) {
                res = i + 1;
            }
        }
        return res;
    }
}
