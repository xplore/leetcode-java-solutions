package io.github.xplore.leetcode.p0137;

import java.util.*;
import java.math.*;

public class Solution {
    public int singleNumber(int[] nums) {
        int once = 0, twice = 0;
        for (int value : nums) {
            once = (once ^ value) & ~twice;
            twice = (twice ^ value) & ~once;
        }
        return once;
    }
}
