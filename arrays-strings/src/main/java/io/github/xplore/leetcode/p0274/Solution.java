package io.github.xplore.leetcode.p0274;

import java.util.*;
import java.math.*;

// Approach: counting sort; papers cited more than n times are counted as n.
// Scan from the highest possible h downwards until at least h papers have h or more citations.
// Time: O(n), Space: O(n).
public class Solution {
    public int hIndex(int[] citations) {
        int citationsLength = citations.length;
        int[] counts = new int[citationsLength + 1];
        // Bucket citation counts (capped at n).
        for (int value : citations) counts[Math.min(value, citationsLength)]++;
        int papers = 0;
        for (int height = citationsLength; height >= 0; height--) {
            // papers = number of papers with at least 'height' citations.
            papers += counts[height];
            if (papers >= height) return height;
        }
        return 0;
    }
}
