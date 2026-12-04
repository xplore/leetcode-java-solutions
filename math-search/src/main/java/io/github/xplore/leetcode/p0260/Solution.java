package io.github.xplore.leetcode.p0260;

import java.util.*;
import java.math.*;

public class Solution {
    public int[] singleNumber(int[] nums) {
        int difference = 0;
        for (int value : nums) difference ^= value;
        int bit = difference & -difference;
        int first = 0;
        for (int value : nums) if ((value & bit) != 0) first ^= value;
        return new int[]{first, difference ^ first};
    }
}
