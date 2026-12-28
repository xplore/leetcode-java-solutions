package io.github.xplore.leetcode.p1665;

import java.util.*;
import java.math.*;

// Approach: Greedy. Execute tasks in descending order of (minimum - actual); the tasks that
// waste the least relative to their entry threshold go last. Simulate and top up energy as needed.
// Time: O(n log n), Space: O(n)
import java.util.Arrays;

public class Solution {
    public int minimumEffort(int[][] tasks) {
        int taskCount = tasks.length;
        // Encode (difference, index) into one long so we can sort primitives without comparators
        long[] sortKeys = new long[taskCount];
        for (int taskIndex = 0; taskIndex < taskCount; taskIndex++) {
            long difference = tasks[taskIndex][1] - tasks[taskIndex][0];
            sortKeys[taskIndex] = (difference + 10000L) * 100000L + taskIndex;
        }
        // Ascending sort; we will walk it from the end to get descending difference
        Arrays.sort(sortKeys);

        // Initialisation: total energy added so far and current energy left
        int initialEnergy = 0;
        int currentEnergy = 0;
        // Main loop: process tasks with the largest difference first
        for (int position = taskCount - 1; position >= 0; position--) {
            int taskIndex = (int) (sortKeys[position] % 100000L);
            int actualCost = tasks[taskIndex][0];
            int minimumRequired = tasks[taskIndex][1];
            // If current energy is below the threshold, top it up with extra initial energy
            if (currentEnergy < minimumRequired) {
                initialEnergy += minimumRequired - currentEnergy;
                currentEnergy = minimumRequired;
            }
            // Spend the actual cost of the task
            currentEnergy -= actualCost;
        }
        // Final result
        return initialEnergy;
    }
}
