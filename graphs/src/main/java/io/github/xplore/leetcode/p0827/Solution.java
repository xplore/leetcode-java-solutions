package io.github.xplore.leetcode.p0827;

import java.util.*;
import java.math.*;

// Approach: label each island with a DFS (iterative) and record its size; for each 0 cell add the sizes of the distinct neighbouring islands plus one.
// Time: O(n^2), Space: O(n^2).
public class Solution {
    public int largestIsland(int[][] grid) {
        int rowCount = grid.length;
        int[][] label = new int[rowCount][rowCount];
        int[] size = new int[rowCount * rowCount + 2];
        int[] stack = new int[rowCount * rowCount];
        // Pass 1: label islands and store sizes.
        int identifier = 1, best = 0;
        for (int rowIndex = 0; rowIndex < rowCount; rowIndex++) {
            for (int innerIndex = 0; innerIndex < rowCount; innerIndex++) {
                if (grid[rowIndex][innerIndex] == 1 && label[rowIndex][innerIndex] == 0) {
                    int stackSize = 0, cnt = 0;
                    stack[stackSize++] = rowIndex * rowCount + innerIndex;
                    label[rowIndex][innerIndex] = identifier;
                    while (stackSize > 0) {
                        int cur = stack[--stackSize];
                        cnt++;
                        int row = cur / rowCount, column = cur % rowCount;
                        if (row > 0 && grid[row - 1][column] == 1 && label[row - 1][column] == 0) {
                            label[row - 1][column] = identifier;
                            stack[stackSize++] = cur - rowCount;
                        }
                        if (row < rowCount - 1 && grid[row + 1][column] == 1 && label[row + 1][column] == 0) {
                            label[row + 1][column] = identifier;
                            stack[stackSize++] = cur + rowCount;
                        }
                        if (column > 0 && grid[row][column - 1] == 1 && label[row][column - 1] == 0) {
                            label[row][column - 1] = identifier;
                            stack[stackSize++] = cur - 1;
                        }
                        if (column < rowCount - 1 && grid[row][column + 1] == 1 && label[row][column + 1] == 0) {
                            label[row][column + 1] = identifier;
                            stack[stackSize++] = cur + 1;
                        }
                    }
                    size[identifier] = cnt;
                    if (cnt > best) best = cnt;
                    identifier++;
                }
            }
        }
        // Pass 2: try flipping each water cell.
        for (int rowIndex = 0; rowIndex < rowCount; rowIndex++) {
            for (int innerIndex = 0; innerIndex < rowCount; innerIndex++) {
                if (grid[rowIndex][innerIndex] == 0) {
                    int first = rowIndex > 0 ? label[rowIndex - 1][innerIndex] : 0;
                    int second = rowIndex < rowCount - 1 ? label[rowIndex + 1][innerIndex] : 0;
                    int column = innerIndex > 0 ? label[rowIndex][innerIndex - 1] : 0;
                    int distance = innerIndex < rowCount - 1 ? label[rowIndex][innerIndex + 1] : 0;
                    // Add each neighbouring island once (avoid double counting equal labels).
                    int total = 1 + size[first];
                    if (second != first) total += size[second];
                    if (column != first && column != second) total += size[column];
                    if (distance != first && distance != second && distance != column) total += size[distance];
                    if (total > best) best = total;
                }
            }
        }
        return best;
    }
}
