package io.github.xplore.leetcode.p0778;

import java.util.*;
import java.math.*;

// Approach: add cells in increasing order of height (time) and union neighbouring active cells; the answer is the time when start and end become connected.
// Time: O(n^2 alpha), Space: O(n^2).
public class Solution {
    private int[] parent;

    public int swimInWater(int[][] grid) {
        int rowCount = grid.length;
        int total = rowCount * rowCount;
        if (total == 1) {
            return grid[0][0];
        }
        // cellAt[height] = the cell having that height.
        int[] cellAt = new int[total];
        for (int rowIndex = 0; rowIndex < rowCount; rowIndex++) {
            for (int innerIndex = 0; innerIndex < rowCount; innerIndex++) {
                cellAt[grid[rowIndex][innerIndex]] = rowIndex * rowCount + innerIndex;
            }
        }
        parent = new int[total];
        for (int index = 0; index < total; index++) {
            parent[index] = index;
        }
        boolean[] active = new boolean[total];
        int last = total - 1;
        // At time t only cells with height <= t are 'active'.
        for (int target = 0; target < total; target++) {
            int column = cellAt[target];
            active[column] = true;
            int row = column / rowCount, col = column % rowCount;
            // Join with active neighbours.
            if (row > 0 && active[column - rowCount]) {
                union(column, column - rowCount);
            }
            if (row < rowCount - 1 && active[column + rowCount]) {
                union(column, column + rowCount);
            }
            if (col > 0 && active[column - 1]) {
                union(column, column - 1);
            }
            if (col < rowCount - 1 && active[column + 1]) {
                union(column, column + 1);
            }
            // Start and end connected: this is the earliest time.
            if (active[0] && active[last] && find(0) == find(last)) {
                return target;
            }
        }
        return total - 1;
    }

    private int find(int cell) {
        while (parent[cell] != cell) {
            parent[cell] = parent[parent[cell]];
            cell = parent[cell];
        }
        return cell;
    }

    private void union(int first, int second) {
        first = find(first);
        second = find(second);
        if (first != second) {
            parent[first] = second;
        }
    }
}
