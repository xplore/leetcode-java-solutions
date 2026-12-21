package io.github.xplore.leetcode.p0803;

import java.util.*;
import java.math.*;

// Approach: reverse time with union-find. Remove all hit bricks first, union the remaining bricks (with a virtual roof node), then add the hits back in reverse order;
// the number of newly roof-connected bricks is the number that would fall.
// Time: O((m*n + h) alpha), Space: O(m*n).
public class Solution {
    private int[] p, sz;

    private int find(int node) {
        while (p[node] != node) {
            p[node] = p[p[node]];
            node = p[node];
        }
        return node;
    }

    private void union(int first, int second) {
        first = find(first);
        second = find(second);
        if (first != second) {
            p[first] = second;
            sz[second] += sz[first];
        }
    }

    public int[] hitBricks(int[][] grid, int[][] hits) {
        // 'top' is a virtual node representing the roof.
        int rowCount = grid.length, columnCount = grid[0].length, top = rowCount * columnCount;
        p = new int[top + 1];
        sz = new int[top + 1];
        for (int index = 0; index <= top; index++) {
            p[index] = index;
            sz[index] = 1;
        }
        int[][] table = new int[rowCount][];
        for (int rowIndex = 0; rowIndex < rowCount; rowIndex++) {
            table[rowIndex] = grid[rowIndex].clone();
        }
        // Remove hit bricks: 1 becomes 0 (an empty cell hit stays negative).
        for (int[] hit : hits) {
            table[hit[0]][hit[1]]--;
        }
        // Union all remaining bricks in the final state.
        for (int rowIndex = 0; rowIndex < rowCount; rowIndex++) {
            for (int columnIndex = 0; columnIndex < columnCount; columnIndex++) {
                if (table[rowIndex][columnIndex] == 1) {
                    int identifier = rowIndex * columnCount + columnIndex;
                    if (rowIndex == 0) union(identifier, top);
                    if (rowIndex > 0 && table[rowIndex - 1][columnIndex] == 1) union(identifier, identifier - columnCount);
                    if (columnIndex > 0 && table[rowIndex][columnIndex - 1] == 1) union(identifier, identifier - 1);
                }
            }
        }
        int[] res = new int[hits.length];
        int[] rowOffsets = {1, -1, 0, 0};
        int[] columnOffsets = {0, 0, 1, -1};
        // Re-add the bricks in reverse and count how many get attached to the roof.
        for (int thirdIndex = hits.length - 1; thirdIndex >= 0; thirdIndex--) {
            int row = hits[thirdIndex][0], column = hits[thirdIndex][1];
            table[row][column]++;
            if (table[row][column] != 1) {
                continue;
            }
            int before = sz[find(top)];
            int identifier = row * columnCount + column;
            if (row == 0) union(identifier, top);
            for (int direction = 0; direction < 4; direction++) {
                int nextRow = row + rowOffsets[direction], nextColumn = column + columnOffsets[direction];
                if (nextRow >= 0 && nextRow < rowCount && nextColumn >= 0 && nextColumn < columnCount && table[nextRow][nextColumn] == 1) {
                    union(identifier, nextRow * columnCount + nextColumn);
                }
            }
            int after = sz[find(top)];
            // Newly connected bricks excluding the restored brick itself.
            res[thirdIndex] = Math.max(0, after - before - 1);
        }
        return res;
    }
}
