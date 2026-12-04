package io.github.xplore.leetcode.p0198;

import java.util.*;
import java.math.*;

public class Solution {
    public int rob(int[] nums) {
        int twoBack = 0, previous = 0;
        for (int value : nums) {
            int current = Math.max(previous, twoBack + value);
            twoBack = previous;
            previous = current;
        }
        return previous;
    }
}
