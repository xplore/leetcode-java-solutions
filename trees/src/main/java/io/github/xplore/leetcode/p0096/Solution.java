package io.github.xplore.leetcode.p0096;

import java.util.*;
import java.math.*;

public class Solution {
    public int numTrees(int n) {
        long count = 1;
        for (int i = 0; i < n; i++) count = count * 2 * (2L * i + 1) / (i + 2);
        return (int) count;
    }
}
