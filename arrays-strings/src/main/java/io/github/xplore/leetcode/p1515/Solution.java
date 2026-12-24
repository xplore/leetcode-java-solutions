package io.github.xplore.leetcode.p1515;

import java.util.*;
import java.math.*;

// Approach: The sum of distances is a convex function, so a local search from the centroid works.
// Try moving in four directions with a step size; when no move improves the sum, halve the step until it is tiny.
// Time: O(P * log(initialStep / precision)) where P is the number of positions, Space: O(1)
public class Solution {
    public double getMinDistSum(int[][] positions) {
        int positionCount = positions.length;

        // Start from the centroid of all customers
        double currentX = 0;
        double currentY = 0;
        for (int[] position : positions) {
            currentX += position[0];
            currentY += position[1];
        }
        currentX /= positionCount;
        currentY /= positionCount;

        double stepSize = 100;
        double precision = 1e-7;
        double[] directionX = {1, -1, 0, 0};
        double[] directionY = {0, 0, 1, -1};
        double bestSum = totalDistance(positions, currentX, currentY);

        // Keep moving to better neighbours; shrink the step when stuck
        while (stepSize > precision) {
            boolean moved = false;
            for (int directionIndex = 0; directionIndex < 4; directionIndex++) {
                double nextX = currentX + directionX[directionIndex] * stepSize;
                double nextY = currentY + directionY[directionIndex] * stepSize;
                double nextSum = totalDistance(positions, nextX, nextY);
                if (nextSum < bestSum) {
                    bestSum = nextSum;
                    currentX = nextX;
                    currentY = nextY;
                    moved = true;
                    break;
                }
            }
            if (!moved) {
                stepSize /= 2;
            }
        }
        return bestSum;
    }

    // Sum of Euclidean distances from the point (centreX, centreY) to every customer
    private double totalDistance(int[][] positions, double centreX, double centreY) {
        double distanceSum = 0;
        for (int[] position : positions) {
            double deltaX = position[0] - centreX;
            double deltaY = position[1] - centreY;
            distanceSum += Math.sqrt(deltaX * deltaX + deltaY * deltaY);
        }
        return distanceSum;
    }
}
