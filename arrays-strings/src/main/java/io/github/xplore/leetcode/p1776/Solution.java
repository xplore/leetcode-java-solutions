package io.github.xplore.leetcode.p1776;

import java.util.*;
import java.math.*;

// Approach: Scan cars from right to left with a monotonic stack of candidate cars ahead.
// Pop cars that are too fast to catch or that merge into another fleet before being reached.
// Time: O(n), Space: O(n)
public class Solution {
    public double[] getCollisionTimes(int[][] cars) {
        int carCount = cars.length;
        double[] collisionTimes = new double[carCount];
        // Stack holds indices of cars that may still be hit by cars behind them.
        int[] candidateStack = new int[carCount];
        int stackSize = 0;

        for (int carIndex = carCount - 1; carIndex >= 0; carIndex--) {
            int position = cars[carIndex][0];
            int speed = cars[carIndex][1];
            double meetTime = -1.0;

            while (stackSize > 0) {
                int aheadIndex = candidateStack[stackSize - 1];
                int aheadPosition = cars[aheadIndex][0];
                int aheadSpeed = cars[aheadIndex][1];

                // A car that is not faster than the one ahead can never catch it.
                if (speed <= aheadSpeed) {
                    stackSize--;
                    continue;
                }

                meetTime = (double) (aheadPosition - position) / (speed - aheadSpeed);
                double aheadCollisionTime = collisionTimes[aheadIndex];

                // If the car ahead merges away before we reach it, it is no longer a target.
                if (aheadCollisionTime > 0 && meetTime > aheadCollisionTime) {
                    stackSize--;
                    continue;
                }
                break;
            }

            // An empty stack means no collision is possible.
            collisionTimes[carIndex] = stackSize == 0 ? -1.0 : meetTime;
            candidateStack[stackSize++] = carIndex;
        }
        return collisionTimes;
    }
}
