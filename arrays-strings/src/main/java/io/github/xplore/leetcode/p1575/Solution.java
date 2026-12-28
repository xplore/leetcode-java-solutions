package io.github.xplore.leetcode.p1575;

import java.util.*;
import java.math.*;

// Approach: Bottom-up DP over remaining fuel; routeCounts[fuelLeft][city] = number of ways to reach finish
// starting at city with fuelLeft, counting the current city if it is the finish (zero-length stop).
// Time: O(cityCount^2 * fuel), Space: O(cityCount * fuel)
public class Solution {
    private static final int MODULUS = 1_000_000_007;

    public int countRoutes(int[] locations, int start, int finish, int fuel) {
        int[] cityPositions = locations;
        int startCity = start;
        int finishCity = finish;
        int totalFuel = fuel;
        int cityCount = cityPositions.length;

        // routeCounts[fuelLeft][city]
        int[][] routeCounts = new int[totalFuel + 1][cityCount];

        for (int fuelLeft = 0; fuelLeft <= totalFuel; fuelLeft++) {
            for (int currentCity = 0; currentCity < cityCount; currentCity++) {
                // Stopping here counts as a route when this is the finish city
                long ways = currentCity == finishCity ? 1 : 0;
                // Try moving to every other city we can afford
                for (int nextCity = 0; nextCity < cityCount; nextCity++) {
                    if (nextCity == currentCity) {
                        continue;
                    }
                    int travelCost = Math.abs(cityPositions[currentCity] - cityPositions[nextCity]);
                    if (travelCost <= fuelLeft) {
                        ways += routeCounts[fuelLeft - travelCost][nextCity];
                    }
                }
                routeCounts[fuelLeft][currentCity] = (int) (ways % MODULUS);
            }
        }
        return routeCounts[totalFuel][startCity];
    }
}
