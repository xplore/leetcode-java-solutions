package io.github.xplore.leetcode.p0810;

import java.util.*;
import java.math.*;

public class Solution {
    public boolean xorGame(int[] nums) {
        if (nums.length % 2 == 0) return true;
        int x = 0;
        for (int v : nums) x ^= v;
        return x == 0;
    }
}
