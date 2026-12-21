package io.github.xplore.leetcode.p0857;

import java.util.*;
import java.math.*;

// Approach: sort workers by wage/quality ratio; sweep, keeping the k smallest qualities with a max-heap.
// Cost for a group = (sum of qualities) * (current worker's ratio).
// Time: O(n log n), Space: O(n).
import java.util.*;

public class Solution {
    public double mincostToHireWorkers(int[] quality, int[] wage, int workerCount) {
        int qualityLength = quality.length;
        Integer[] idx = new Integer[qualityLength];
        for (int qualityIndex = 0; qualityIndex < qualityLength; qualityIndex++) idx[qualityIndex] = qualityIndex;
        // Sort by the ratio wage / quality (compared via cross-multiplication).
        Arrays.sort(idx, (first, second) -> Long.compare((long) wage[first] * quality[second], (long) wage[second] * quality[first]));
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());
        long sumQ = 0;
        double best = Double.MAX_VALUE;
        for (int index : idx) {
            heap.add(quality[index]);
            sumQ += quality[index];
            // Keep only the k workers with the smallest total quality.
            if (heap.size() > workerCount) sumQ -= heap.poll();
            // The current ratio is the highest in the group, so it sets the pay rate.
            if (heap.size() == workerCount) best = Math.min(best, sumQ * ((double) wage[index] / quality[index]));
        }
        return best;
    }
}
