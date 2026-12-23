package io.github.xplore.leetcode.p1453;

import java.util.*;
import java.math.*;

// Approach: The best circle can be slid until a dart lies on its edge, so anchor each dart and sweep the circle centre around it.
// Every other dart within 2r covers an angle interval of valid centre directions; the largest interval overlap is the answer.
// Time: O(n^2 log n), Space: O(n)
import java.util.*;

public class Solution {
    public int numPoints(int[][] darts, int r) {
        int dartCount = darts.length;
        double radius = r;
        double fullTurn = 2 * Math.PI;
        // at least one dart always fits
        int bestCount = 1;
        // each interval is stored twice (original and shifted by a full turn) to handle wrap-around
        double[] intervalStarts = new double[2 * dartCount];
        double[] intervalEnds = new double[2 * dartCount];
        for (int anchorIndex = 0; anchorIndex < dartCount; anchorIndex++) {
            int intervalCount = 0;
            // build the angle interval for every other dart that can share a circle with the anchor
            for (int otherIndex = 0; otherIndex < dartCount; otherIndex++) {
                if (otherIndex == anchorIndex) {
                    continue;
                }
                double deltaX = darts[otherIndex][0] - darts[anchorIndex][0];
                double deltaY = darts[otherIndex][1] - darts[anchorIndex][1];
                double distance = Math.sqrt(deltaX * deltaX + deltaY * deltaY);
                if (distance > 2 * radius) {
                    continue;
                }
                double direction = Math.atan2(deltaY, deltaX);
                double halfSpread = Math.acos(distance / (2 * radius));
                double intervalStart = direction - halfSpread;
                if (intervalStart < 0) {
                    intervalStart += fullTurn;
                }
                double intervalEnd = intervalStart + 2 * halfSpread;
                intervalStarts[intervalCount] = intervalStart;
                intervalEnds[intervalCount] = intervalEnd;
                intervalCount++;
                intervalStarts[intervalCount] = intervalStart + fullTurn;
                intervalEnds[intervalCount] = intervalEnd + fullTurn;
                intervalCount++;
            }
            if (intervalCount == 0) {
                continue;
            }
            // sweep: at each interval start, open intervals = started minus already finished
            Arrays.sort(intervalStarts, 0, intervalCount);
            Arrays.sort(intervalEnds, 0, intervalCount);
            int finishedCount = 0;
            for (int startIndex = 0; startIndex < intervalCount; startIndex++) {
                while (intervalEnds[finishedCount] < intervalStarts[startIndex] - 1e-9) {
                    finishedCount++;
                }
                // open intervals plus the anchor dart itself
                bestCount = Math.max(bestCount, startIndex + 1 - finishedCount + 1);
            }
        }
        return bestCount;
    }
}
