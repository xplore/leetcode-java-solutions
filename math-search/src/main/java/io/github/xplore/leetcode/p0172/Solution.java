package io.github.xplore.leetcode.p0172;

import java.util.*;
import java.math.*;

public class Solution {
    public int trailingZeroes(int n) {
        int count = 0;
        while (n > 0) {
            n /= 5;
            count += n;
        }
        return count;
    }
}
