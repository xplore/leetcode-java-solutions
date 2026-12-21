package io.github.xplore.leetcode.p0137;

import java.util.*;
import java.math.*;

// Approach: bitwise state machine counting each bit modulo 3 with two variables (once, twice).
// Time: O(n), Space: O(1).
public class Solution {
    public int singleNumber(int[] nums) {
        int once = 0, twice = 0;
        for (int value : nums) {
            // 'once' gets bits seen 1 mod 3 times; 'twice' gets bits seen 2 mod 3 times.
            once = (once ^ value) & ~twice;
            twice = (twice ^ value) & ~once;
        }
        return once;
    }
}
