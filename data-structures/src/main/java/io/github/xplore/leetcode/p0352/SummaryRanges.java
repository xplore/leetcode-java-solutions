package io.github.xplore.leetcode.p0352;

import java.util.*;
import java.math.*;

import java.util.*;
public class SummaryRanges {
    private final TreeMap<Integer, int[]> intervals = new TreeMap<>();
    public SummaryRanges() {}
    public void addNum(int value) {
        Map.Entry<Integer, int[]> lower = intervals.floorEntry(value);
        if (lower != null && lower.getValue()[1] >= value) return;
        Map.Entry<Integer, int[]> upper = intervals.ceilingEntry(value);
        boolean joinsLeft = lower != null && lower.getValue()[1] + 1 == value;
        boolean joinsRight = upper != null && upper.getKey() == value + 1;
        if (joinsLeft && joinsRight) {
            lower.getValue()[1] = upper.getValue()[1];
            intervals.remove(upper.getKey());
        } else if (joinsLeft) {
            lower.getValue()[1] = value;
        } else if (joinsRight) {
            int end = upper.getValue()[1];
            intervals.remove(upper.getKey());
            intervals.put(value, new int[]{value, end});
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
