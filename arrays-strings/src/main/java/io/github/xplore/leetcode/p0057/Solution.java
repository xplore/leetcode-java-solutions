package io.github.xplore.leetcode.p0057;

import java.util.*;
import java.math.*;

// Approach: single pass in three phases.
// 1) copy intervals ending before the new one starts; 2) merge all intervals overlapping it; 3) copy the remaining intervals.
// Time: O(n), Space: O(n).
import java.util.*;
public class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> result = new ArrayList<>();
        int index = 0;
        // Phase 1: intervals entirely before the new interval.
        while (index < intervals.length && intervals[index][1] < newInterval[0]) result.add(intervals[index++]);
        int start = newInterval[0], end = newInterval[1];
        // Phase 2: merge every interval that overlaps the new interval.
        while (index < intervals.length && intervals[index][0] <= end) {
            start = Math.min(start, intervals[index][0]);
            end = Math.max(end, intervals[index][1]);
            index++;
        }
        // Add the merged interval.
        result.add(new int[]{start, end});
        // Phase 3: intervals entirely after.
        while (index < intervals.length) result.add(intervals[index++]);
        return result.toArray(new int[result.size()][]);
    }
}
