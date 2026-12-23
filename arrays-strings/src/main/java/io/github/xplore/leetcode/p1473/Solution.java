package io.github.xplore.leetcode.p1473;

import java.util.*;
import java.math.*;

// Approach: DP house by house; paintCost[color][neighborhoods] is the cheapest cost so far with the last house in that color.
// Instead of trying every previous color, keep the cheapest and second cheapest previous color for each neighborhood count.
// Time: O(m * n * target), Space: O(n * target)
public class Solution {
    public int minCost(int[] houses, int[][] cost, int m, int n, int target) {
        int houseCount = m;
        int colorCount = n;
        int neighborhoodTarget = target;
        int infinity = 1_000_000_000;
        int[][] previousCost = new int[colorCount + 1][neighborhoodTarget + 1];
        int[][] currentCost = new int[colorCount + 1][neighborhoodTarget + 1];
        for (int[] row : previousCost) {
            java.util.Arrays.fill(row, infinity);
        }
        // first house starts the first neighborhood
        for (int color = 1; color <= colorCount; color++) {
            if (houses[0] == 0) {
                previousCost[color][1] = cost[0][color - 1];
            } else if (houses[0] == color) {
                previousCost[color][1] = 0;
            }
        }
        int[] cheapestValue = new int[neighborhoodTarget + 1];
        int[] cheapestColor = new int[neighborhoodTarget + 1];
        int[] secondCheapestValue = new int[neighborhoodTarget + 1];
        for (int houseIndex = 1; houseIndex < houseCount; houseIndex++) {
            // cheapest two previous colors for each neighborhood count
            for (int neighborhoods = 1; neighborhoods <= neighborhoodTarget; neighborhoods++) {
                cheapestValue[neighborhoods] = infinity;
                cheapestColor[neighborhoods] = 0;
                secondCheapestValue[neighborhoods] = infinity;
                for (int color = 1; color <= colorCount; color++) {
                    int value = previousCost[color][neighborhoods];
                    if (value < cheapestValue[neighborhoods]) {
                        secondCheapestValue[neighborhoods] = cheapestValue[neighborhoods];
                        cheapestValue[neighborhoods] = value;
                        cheapestColor[neighborhoods] = color;
                    } else if (value < secondCheapestValue[neighborhoods]) {
                        secondCheapestValue[neighborhoods] = value;
                    }
                }
            }
            // choose the color of the current house
            for (int color = 1; color <= colorCount; color++) {
                boolean colorAllowed = houses[houseIndex] == 0 || houses[houseIndex] == color;
                int paintCost = houses[houseIndex] == 0 ? cost[houseIndex][color - 1] : 0;
                for (int neighborhoods = 1; neighborhoods <= neighborhoodTarget; neighborhoods++) {
                    if (!colorAllowed) {
                        currentCost[color][neighborhoods] = infinity;
                        continue;
                    }
                    // same color as the previous house keeps the neighborhood count
                    int bestBefore = previousCost[color][neighborhoods];
                    // a different color starts a new neighborhood
                    if (neighborhoods > 1) {
                        int otherColorBest = cheapestColor[neighborhoods - 1] == color
                                ? secondCheapestValue[neighborhoods - 1]
                                : cheapestValue[neighborhoods - 1];
                        bestBefore = Math.min(bestBefore, otherColorBest);
                    }
                    currentCost[color][neighborhoods] = bestBefore >= infinity ? infinity : bestBefore + paintCost;
                }
            }
            int[][] swapCost = previousCost;
            previousCost = currentCost;
            currentCost = swapCost;
        }
        // best final color with exactly target neighborhoods
        int answer = infinity;
        for (int color = 1; color <= colorCount; color++) {
            answer = Math.min(answer, previousCost[color][neighborhoodTarget]);
        }
        return answer >= infinity ? -1 : answer;
    }
}
