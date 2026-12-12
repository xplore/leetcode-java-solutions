package io.github.xplore.leetcode.p0815;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    public int numBusesToDestination(int[][] routes, int source, int target) {
        if (source == target) return 0;
        Map<Integer, List<Integer>> stopToRoutes = new HashMap<>();
        for (int i = 0; i < routes.length; i++) {
            for (int s : routes[i]) {
                stopToRoutes.computeIfAbsent(s, k -> new ArrayList<>()).add(i);
            }
        }
        if (!stopToRoutes.containsKey(source) || !stopToRoutes.containsKey(target)) return -1;
        boolean[] usedRoute = new boolean[routes.length];
        Set<Integer> seenStop = new HashSet<>();
        seenStop.add(source);
        int[] queue = new int[routes.length];
        int head = 0, tail = 0;
        for (int r : stopToRoutes.get(source)) {
            usedRoute[r] = true;
            queue[tail++] = r;
        }
        int buses = 1;
        while (head < tail) {
            int end = tail;
            while (head < end) {
                int r = queue[head++];
                for (int s : routes[r]) {
                    if (s == target) return buses;
                    if (!seenStop.add(s)) continue;
                    for (int nr : stopToRoutes.get(s)) {
                        if (!usedRoute[nr]) {
                            usedRoute[nr] = true;
                            queue[tail++] = nr;
                        }
                    }
                }
            }
            buses++;
        }
        return -1;
    }
}
