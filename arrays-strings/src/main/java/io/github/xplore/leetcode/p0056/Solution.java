package io.github.xplore.leetcode.p0056;

import java.util.*;
import java.math.*;

import java.util.Arrays;
public class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        int count = 0;
        for (int[] interval : intervals) {
            if (count == 0 || intervals[count - 1][1] < interval[0]) {
                intervals[count++] = interval;
            } else {
                intervals[count - 1][1] = Math.max(intervals[count - 1][1], interval[1]);
            }
        }
        return Arrays.copyOf(intervals, count);
    }
}
