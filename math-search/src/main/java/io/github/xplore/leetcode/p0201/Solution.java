package io.github.xplore.leetcode.p0201;

import java.util.*;
import java.math.*;

// Approach: clear the lowest set bit of right until it is no larger than left; what remains is the common binary prefix.
// Time: O(log n), Space: O(1).
public class Solution {
    public int rangeBitwiseAnd(int left, int right) {
        while (right > left) right &= right - 1;
        return right;
    }
}
