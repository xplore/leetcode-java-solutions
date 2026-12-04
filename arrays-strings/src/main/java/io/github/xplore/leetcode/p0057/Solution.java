package io.github.xplore.leetcode.p0057;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> result = new ArrayList<>();
        int index = 0;
        while (index < intervals.length && intervals[index][1] < newInterval[0]) result.add(intervals[index++]);
        int start = newInterval[0], end = newInterval[1];
        while (index < intervals.length && intervals[index][0] <= end) {
            start = Math.min(start, intervals[index][0]);
            end = Math.max(end, intervals[index][1]);
            index++;
        }
        result.add(new int[]{start, end});
        while (index < intervals.length) result.add(intervals[index++]);
        return result.toArray(new int[result.size()][]);
    }
}
