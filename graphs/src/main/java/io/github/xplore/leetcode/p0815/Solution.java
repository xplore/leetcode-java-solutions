package io.github.xplore.leetcode.p0815;

import java.util.*;
import java.math.*;

// Approach: BFS over bus routes (not stops): a stop maps to the routes serving it, and each BFS level is one more bus taken.
// Time: O(total stops), Space: O(total stops).
import java.util.*;

public class Solution {
    public int numBusesToDestination(int[][] routes, int source, int target) {
        if (source == target) return 0;
        // Map each stop to the routes that serve it.
        Map<Integer, List<Integer>> stopToRoutes = new HashMap<>();
        for (int routeIndex = 0; routeIndex < routes.length; routeIndex++) {
            for (int sum : routes[routeIndex]) {
                stopToRoutes.computeIfAbsent(sum, key -> new ArrayList<>()).add(routeIndex);
            }
        }
        if (!stopToRoutes.containsKey(source) || !stopToRoutes.containsKey(target)) return -1;
        boolean[] usedRoute = new boolean[routes.length];
        Set<Integer> seenStop = new HashSet<>();
        seenStop.add(source);
        int[] queue = new int[routes.length];
        int head = 0, tail = 0;
        // Start with all routes through the source.
        for (int right : stopToRoutes.get(source)) {
            usedRoute[right] = true;
            queue[tail++] = right;
        }
        int buses = 1;
        while (head < tail) {
            int end = tail;
            while (head < end) {
                int right = queue[head++];
                // Check every stop on this route; board other routes there.
                for (int sum : routes[right]) {
                    if (sum == target) return buses;
                    if (!seenStop.add(sum)) continue;
                    for (int nextRoute : stopToRoutes.get(sum)) {
                        if (!usedRoute[nextRoute]) {
                            usedRoute[nextRoute] = true;
                            queue[tail++] = nextRoute;
                        }
                    }
                }
            }
            buses++;
        }
        return -1;
    }
}
