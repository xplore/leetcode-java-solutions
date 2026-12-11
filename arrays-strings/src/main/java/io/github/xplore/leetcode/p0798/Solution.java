package io.github.xplore.leetcode.p0798;

import java.util.*;
import java.math.*;

public class Solution {
    public int bestRotation(int[] nums) {
        int n = nums.length;
        int[] diff = new int[n];
        for (int i = 0; i < n; i++) {
            int low = (i + 1) % n;
            int high = (i - nums[i] + n + 1) % n;
            diff[low]++;
            diff[high]--;
            if (low >= high) {
                diff[0]++;
            }
        }
        int best = 0, bestScore = Integer.MIN_VALUE, score = 0;
        for (int k = 0; k < n; k++) {
            score += diff[k];
            if (score > bestScore) {
                bestScore = score;
                best = k;
            }
        }
        return best;
    }
}
