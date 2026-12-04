package io.github.xplore.leetcode.p0062;

import java.util.*;
import java.math.*;

public class Solution {
    public int uniquePaths(int m, int n) {
        int choose = Math.min(m - 1, n - 1);
        int steps = m + n - 2;
        long paths = 1;
        for (int i = 1; i <= choose; i++) paths = paths * (steps - choose + i) / i;
        return (int) paths;
    }
}
