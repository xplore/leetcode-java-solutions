package io.github.xplore.leetcode.p1499;

import java.util.*;
import java.math.*;

// Approach: For points ordered by x, the value for a pair (earlier, later) is (yEarlier - xEarlier) + (xLater + yLater).
// A monotonic deque keeps the earlier points within distance k of the current x, ordered by decreasing (y - x).
// Time: O(n), Space: O(n)
import java.util.*;

public class Solution {
    public int findMaxValueOfEquation(int[][] points, int k) {
        int pointCount = points.length;
        int maxDifference = k;
        // Deque of point indexes whose (y - x) values are strictly decreasing from front to back
        int[] dequeIndexes = new int[pointCount];
        int dequeHead = 0;
        int dequeTail = 0;
        int bestValue = Integer.MIN_VALUE;

        for (int pointIndex = 0; pointIndex < pointCount; pointIndex++) {
            int currentX = points[pointIndex][0];
            int currentY = points[pointIndex][1];

            // Drop earlier points whose x is too far away from the current x
            while (dequeHead < dequeTail && currentX - points[dequeIndexes[dequeHead]][0] > maxDifference) {
                dequeHead++;
            }

            // The front holds the best (y - x) among valid earlier points, so combine it with the current point
            if (dequeHead < dequeTail) {
                int frontIndex = dequeIndexes[dequeHead];
                int candidateValue = points[frontIndex][1] - points[frontIndex][0] + currentX + currentY;
                bestValue = Math.max(bestValue, candidateValue);
            }

            // Remove back entries that are worse than the current point, since the current one lasts longer
            int currentKey = currentY - currentX;
            while (dequeHead < dequeTail
                    && points[dequeIndexes[dequeTail - 1]][1] - points[dequeIndexes[dequeTail - 1]][0] <= currentKey) {
                dequeTail--;
            }
            dequeIndexes[dequeTail++] = pointIndex;
        }
        // At least one valid pair is guaranteed by the problem
        return bestValue;
    }
}
