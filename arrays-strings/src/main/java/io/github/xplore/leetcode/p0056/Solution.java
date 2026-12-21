package io.github.xplore.leetcode.p0056;

import java.util.*;
import java.math.*;

// Approach: sort intervals by start, then sweep and merge overlapping ones in place.
// Time: O(n log n), Space: O(1) extra (besides sorting).
import java.util.Arrays;
public class Solution {
    public int[][] merge(int[][] intervals) {
        // Order intervals by start time.
        Arrays.sort(intervals, (first, second) -> Integer.compare(first[0], second[0]));
        int count = 0;
        for (int[] interval : intervals) {
            // No overlap with the last merged interval: keep this one as a new interval.
            if (count == 0 || intervals[count - 1][1] < interval[0]) {
                intervals[count++] = interval;
            // Overlap: extend the last merged interval's end.
            } else {
                intervals[count - 1][1] = Math.max(intervals[count - 1][1], interval[1]);
            }
        }
        return Arrays.copyOf(intervals, count);
    }
}
