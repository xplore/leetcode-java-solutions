package io.github.xplore.leetcode.p0201;

import java.util.*;
import java.math.*;

public class Solution {
    public int rangeBitwiseAnd(int left, int right) {
        while (right > left) right &= right - 1;
        return right;
    }
}
