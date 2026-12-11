package io.github.xplore.leetcode.p0757;

import java.util.*;
import java.math.*;

public class Solution {
    public int intersectionSizeTwo(int[][] intervals) {
        java.util.Arrays.sort(intervals, (x, y) -> x[1] != y[1] ? Integer.compare(x[1], y[1]) : Integer.compare(y[0], x[0]));
        int largest = -1, second = -1, size = 0;
        for (int[] interval : intervals) {
            int start = interval[0], end = interval[1];
            if (start > largest) {
                size += 2;
                second = end - 1;
                largest = end;
            } else if (start > second) {
                size++;
                second = largest;
                largest = end;
            }
        }
        return size;
    }
}
