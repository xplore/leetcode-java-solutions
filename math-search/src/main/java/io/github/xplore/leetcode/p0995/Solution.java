package io.github.xplore.leetcode.p0995;

import java.util.*;
import java.math.*;

public class Solution {
    public int minKBitFlips(int[] nums, int k) {
        int n = nums.length;
        int flipped = 0, res = 0;
        for (int i = 0; i < n; i++) {
            if (i >= k && nums[i - k] == 2) {
                flipped ^= 1;
            }
            if (nums[i] == flipped) {
                if (i + k > n) {
                    return -1;
                }
                nums[i] = 2;
                flipped ^= 1;
                res++;
            }
        }
        return res;
    }
}
