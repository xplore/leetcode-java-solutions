package io.github.xplore.leetcode.p0045;

import java.util.*;
import java.math.*;

public class Solution {
    public int jump(int[] nums) {
        int jumps = 0, end = 0, farthest = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);
            if (i == end) {
                jumps++;
                end = farthest;
                if (end >= nums.length - 1) break;
            }
        }
        return jumps;
    }
}
