package io.github.xplore.leetcode.p1298;

import java.util.*;
import java.math.*;

// Approach: BFS over boxes we can open: a box is processed when we both hold it and it is open (initially or via a key). Collect candies, keys and nested boxes as we go.
// Time: O(n + keys + boxes), Space: O(n).
public class Solution {
    public int maxCandies(int[] status, int[] candies, int[][] keys, int[][] containedBoxes, int[] initialBoxes) {
        int statusLength = status.length;
        // have = boxes we hold, open = boxes we can open, used = boxes processed.
        boolean[] have = new boolean[statusLength];
        boolean[] used = new boolean[statusLength];
        boolean[] open = new boolean[statusLength];
        for (int statusIndex = 0; statusIndex < statusLength; statusIndex++) {
            open[statusIndex] = status[statusIndex] == 1;
        }
        int[] values = new int[statusLength];
        int height = 0;
        int target = 0;
        for (int initialBoxe : initialBoxes) {
            have[initialBoxe] = true;
        }
        // Start from the initial boxes that are open.
        for (int initialBoxe : initialBoxes) {
            if (open[initialBoxe] && !used[initialBoxe]) {
                used[initialBoxe] = true;
                values[target++] = initialBoxe;
            }
        }
        int total = 0;
        // Open the box: take its candies.
        while (height < target) {
            int second = values[height++];
            total += candies[second];
            // Keys may unlock boxes we already hold.
            for (int count : keys[second]) {
                open[count] = true;
                if (have[count] && !used[count]) {
                    used[count] = true;
                    values[target++] = count;
                }
            }
            // Contained boxes join our collection; open ones are processed.
            for (int count : containedBoxes[second]) {
                have[count] = true;
                if (open[count] && !used[count]) {
                    used[count] = true;
                    values[target++] = count;
                }
            }
        }
        return total;
    }
}
