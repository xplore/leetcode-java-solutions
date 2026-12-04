package io.github.xplore.leetcode.p0055;

import java.util.*;
import java.math.*;

public class Solution {
    public boolean canJump(int[] nums) {
        int farthest = 0;
        for (int i = 0; i <= farthest && i < nums.length; i++) {
            farthest = Math.max(farthest, i + nums[i]);
            if (farthest >= nums.length - 1) return true;
        }
        return false;
    }
}
