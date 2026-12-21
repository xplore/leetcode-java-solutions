package io.github.xplore.leetcode.p0765;

import java.util.*;
import java.math.*;

// Approach: each couple of seats links two couple-ids; connected components in this graph form cycles, and a cycle of size s needs s - 1 swaps.
// Total swaps = couples - components (union-find).
// Time: O(n alpha(n)), Space: O(n).
public class Solution {
    private int[] parent;

    public int minSwapsCouples(int[] row) {
        int size = row.length >> 1;
        parent = new int[size];
        for (int index = 0; index < size; index++) {
            parent[index] = index;
        }
        int components = size;
        for (int index = 0; index < size; index++) {
            // Link the couple ids sitting together.
            int first = find(row[2 * index] >> 1);
            int second = find(row[2 * index + 1] >> 1);
            if (first != second) {
                parent[first] = second;
                // Merging two components saves one swap.
                components--;
            }
        }
        return size - components;
    }

    private int find(int couple) {
        while (parent[couple] != couple) {
            parent[couple] = parent[parent[couple]];
            couple = parent[couple];
        }
        return couple;
    }
}
