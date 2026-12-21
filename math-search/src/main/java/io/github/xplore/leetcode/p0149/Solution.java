package io.github.xplore.leetcode.p0149;

import java.util.*;
import java.math.*;

// Approach: for each point, count points with the same reduced direction (slope) from it using a hash map.
// Directions are normalised by gcd and sign, then packed into a long key.
// Time: O(n^2 log), Space: O(n).
import java.util.*;
public class Solution {
    public int maxPoints(int[][] points) {
        int best = 1;
        // Stop early when the remaining points cannot beat the best.
        for (int index = 0; index < points.length && points.length - index > best; index++) {
            Map<Long, Integer> slopes = new HashMap<>();
            for (int pointIndex = index + 1; pointIndex < points.length; pointIndex++) {
                int xDelta = points[pointIndex][0] - points[index][0];
                int yDelta = points[pointIndex][1] - points[index][1];
                // Reduce the direction vector by the gcd.
                int divisor = gcd(Math.abs(xDelta), Math.abs(yDelta));
                xDelta /= divisor;
                yDelta /= divisor;
                // Normalise the sign so opposite directions are the same line.
                if (xDelta < 0 || (xDelta == 0 && yDelta < 0)) {
                    xDelta = -xDelta;
                    yDelta = -yDelta;
                }
                // Pack the two ints into one long key.
                long key = ((long) xDelta << 32) | (yDelta & 0xffffffffL);
                int count = slopes.merge(key, 1, Integer::sum);
                best = Math.max(best, count + 1);
            }
        }
        return best;
    }
    private int gcd(int first, int second) {
        while (second != 0) {
            int remainder = first % second;
            first = second;
            second = remainder;
        }
        return first;
    }
}
