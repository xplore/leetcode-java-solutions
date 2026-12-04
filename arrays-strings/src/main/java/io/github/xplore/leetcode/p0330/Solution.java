package io.github.xplore.leetcode.p0330;

import java.util.*;
import java.math.*;

public class Solution {
    public int minPatches(int[] nums, int n) {
        long missing = 1;
        int index = 0, patches = 0;
        while (missing <= n) {
            if (index < nums.length && nums[index] <= missing) missing += nums[index++];
            else {
                missing *= 2;
                patches++;
            }
        }
        return patches;
    }
}
