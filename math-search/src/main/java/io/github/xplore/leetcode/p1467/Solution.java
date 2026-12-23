package io.github.xplore.leetcode.p1467;

import java.util.*;
import java.math.*;

// Approach: Count all ways to split the balls with a DP over colors. State = (balls placed in box one, distinct colors in box one minus box two).
// For each color choose how many go to box one; C(count, chosen) counts which physical balls. Divide good splits by C(total, total/2).
// Time: O(colorCount * totalBalls/2 * colorCount * maxCount), Space: O(totalBalls * colorCount)
public class Solution {
    public double getProbability(int[] balls) {
        int colorCount = balls.length;
        int totalBalls = 0;
        for (int ballsOfColor : balls) {
            totalBalls += ballsOfColor;
        }
        int half = totalBalls / 2;
        // Pascal triangle of binomial coefficients (exact in double for these sizes)
        double[][] choose = new double[totalBalls + 1][totalBalls + 1];
        for (int rowIndex = 0; rowIndex <= totalBalls; rowIndex++) {
            choose[rowIndex][0] = 1;
            for (int columnIndex = 1; columnIndex <= rowIndex; columnIndex++) {
                choose[rowIndex][columnIndex] = choose[rowIndex - 1][columnIndex - 1] + choose[rowIndex - 1][columnIndex];
            }
        }
        // ways[boxOneCount][difference + offset] = number of ways so far
        int offset = colorCount;
        int width = 2 * colorCount + 1;
        double[][] ways = new double[half + 1][width];
        ways[0][offset] = 1;
        // add colors one at a time
        for (int colorIndex = 0; colorIndex < colorCount; colorIndex++) {
            int colorBalls = balls[colorIndex];
            double[][] nextWays = new double[half + 1][width];
            for (int boxOneCount = 0; boxOneCount <= half; boxOneCount++) {
                for (int difference = 0; difference < width; difference++) {
                    double currentWays = ways[boxOneCount][difference];
                    if (currentWays == 0) {
                        continue;
                    }
                    // choose how many balls of this color go to box one
                    for (int sentToBoxOne = 0; sentToBoxOne <= colorBalls; sentToBoxOne++) {
                        int newBoxOneCount = boxOneCount + sentToBoxOne;
                        if (newBoxOneCount > half) {
                            break;
                        }
                        int sentToBoxTwo = colorBalls - sentToBoxOne;
                        int newDifference = difference + (sentToBoxOne > 0 ? 1 : 0) - (sentToBoxTwo > 0 ? 1 : 0);
                        nextWays[newBoxOneCount][newDifference] += currentWays * choose[colorBalls][sentToBoxOne];
                    }
                }
            }
            ways = nextWays;
        }
        // good splits have half the balls in box one and equal distinct counts
        return ways[half][offset] / choose[totalBalls][half];
    }
}
