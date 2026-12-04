package io.github.xplore.leetcode.p0334;

import java.util.*;
import java.math.*;

public class Solution {
    public boolean increasingTriplet(int[] nums) {
        int first = Integer.MAX_VALUE, second = Integer.MAX_VALUE;
        for (int value : nums) {
            if (value <= first) first = value;
            else if (value <= second) second = value;
            else return true;
        }
        return false;
    }
}
