package io.github.xplore.leetcode.p0857;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    public double mincostToHireWorkers(int[] quality, int[] wage, int k) {
        int n = quality.length;
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, (a, b) -> Long.compare((long) wage[a] * quality[b], (long) wage[b] * quality[a]));
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        long sumQ = 0;
        double best = Double.MAX_VALUE;
        for (int i : idx) {
            pq.add(quality[i]);
            sumQ += quality[i];
            if (pq.size() > k) sumQ -= pq.poll();
            if (pq.size() == k) best = Math.min(best, sumQ * ((double) wage[i] / quality[i]));
        }
        return best;
    }
}
