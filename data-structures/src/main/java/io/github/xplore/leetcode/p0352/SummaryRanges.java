package io.github.xplore.leetcode.p0352;

import java.util.*;
import java.math.*;

// Approach: TreeMap from interval start to [start, end]; a new number either extends, merges or creates intervals.
// Time: O(log n) per add, Space: O(n).
import java.util.*;
public class SummaryRanges {
    private final TreeMap<Integer, int[]> intervals = new TreeMap<>();
    public SummaryRanges() {}
    public void addNum(int value) {
        // Interval starting at or before the value.
        Map.Entry<Integer, int[]> lower = intervals.floorEntry(value);
        // Already covered.
        if (lower != null && lower.getValue()[1] >= value) return;
        Map.Entry<Integer, int[]> upper = intervals.ceilingEntry(value);
        // Does the value touch the interval on the left and/or the right?
        boolean joinsLeft = lower != null && lower.getValue()[1] + 1 == value;
        boolean joinsRight = upper != null && upper.getKey() == value + 1;
        // Bridges two intervals: merge them.
        if (joinsLeft && joinsRight) {
            lower.getValue()[1] = upper.getValue()[1];
            intervals.remove(upper.getKey());
        // Extends the left interval.
        } else if (joinsLeft) {
            lower.getValue()[1] = value;
        // Extends the right interval downwards (re-key it).
        } else if (joinsRight) {
            int end = upper.getValue()[1];
            intervals.remove(upper.getKey());
            intervals.put(value, new int[]{value, end});
        // Isolated value: new interval.
        } else {
            intervals.put(value, new int[]{value, value});
        }
    }
    public int[][] getIntervals() {
        int[][] result = new int[intervals.size()][2];
        int index = 0;
        for (int[] interval : intervals.values()) {
            result[index][0] = interval[0];
            result[index++][1] = interval[1];
        }
        return result;
    }
}
