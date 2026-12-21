package io.github.xplore.leetcode.p0502;

import java.util.*;
import java.math.*;

// Approach: greedy with a max-heap. Sort projects by required capital; repeatedly add all affordable projects to the heap and take the one with the most profit.
// Time: O(n log n), Space: O(n).
import java.util.*;
public class Solution {
    public int findMaximizedCapital(int maxProjects, int initialCapital, int[] profits, int[] capital) {
        // Pack (capital, profit) into one long so sorting orders by capital.
        long[] projects = new long[profits.length];
        for (int profitIndex = 0; profitIndex < profits.length; profitIndex++) projects[profitIndex] = ((long) capital[profitIndex] << 32) | profits[profitIndex];
        Arrays.sort(projects);
        PriorityQueue<Integer> available = new PriorityQueue<>(Comparator.reverseOrder());
        int index = 0;
        while (maxProjects-- > 0) {
            // Add every project we can currently afford.
            while (index < projects.length && (projects[index] >>> 32) <= initialCapital) {
                available.add((int) projects[index++]);
            }
            if (available.isEmpty()) break;
            // Do the most profitable affordable project.
            initialCapital += available.remove();
        }
        return initialCapital;
    }
}
