package io.github.xplore.leetcode.p0757;

import java.util.*;
import java.math.*;

// Approach: greedy. Sort intervals by end (ties by start descending) and keep the two largest chosen points; add the minimum points needed for each interval.
// Time: O(n log n), Space: O(1).
public class Solution {
    public int intersectionSizeTwo(int[][] intervals) {
        java.util.Arrays.sort(intervals, (item, otherItem) -> item[1] != otherItem[1] ? Integer.compare(item[1], otherItem[1]) : Integer.compare(otherItem[0], item[0]));
        int largest = -1, second = -1, size = 0;
        for (int[] interval : intervals) {
            int start = interval[0], end = interval[1];
            // Interval contains none of the chosen points: add its last two points.
            if (start > largest) {
                size += 2;
                second = end - 1;
                largest = end;
            // Contains only the largest chosen point: add one more (the end).
            } else if (start > second) {
                size++;
                second = largest;
                largest = end;
            }
        }
        return size;
    }
}
