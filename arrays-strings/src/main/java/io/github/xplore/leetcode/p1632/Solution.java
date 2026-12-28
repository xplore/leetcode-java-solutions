package io.github.xplore.leetcode.p1632;

import java.util.*;
import java.math.*;

// Approach: Sort all cells by value; process groups of equal values. Inside a group, union cells sharing a row or column
// (union-find over row and column nodes), then each component gets rank = max(best rank in its rows/cols) + 1.
// Time: O(R*C*log(R*C)), Space: O(R*C)
import java.util.Arrays;

public class Solution {
    public int[][] matrixRankTransform(int[][] matrix) {
        int rowCount = matrix.length;
        int columnCount = matrix[0].length;
        int cellCount = rowCount * columnCount;

        // Encode (value, flat index) into one long so a primitive sort orders cells by value.
        long[] sortedCells = new long[cellCount];
        for (int rowIndex = 0; rowIndex < rowCount; rowIndex++) {
            for (int columnIndex = 0; columnIndex < columnCount; columnIndex++) {
                int flatIndex = rowIndex * columnCount + columnIndex;
                long shiftedValue = (long) matrix[rowIndex][columnIndex] + 1_000_000_000L;
                sortedCells[flatIndex] = (shiftedValue << 20) | flatIndex;
            }
        }
        Arrays.sort(sortedCells);

        int[][] answer = new int[rowCount][columnCount];
        // Largest rank assigned so far in each row and each column.
        int[] rowBestRank = new int[rowCount];
        int[] columnBestRank = new int[columnCount];
        // Union-find over rowCount row nodes followed by columnCount column nodes.
        int[] parent = new int[rowCount + columnCount];
        int[] componentRank = new int[rowCount + columnCount];
        for (int node = 0; node < parent.length; node++) {
            parent[node] = node;
        }
        int indexMask = (1 << 20) - 1;

        int groupStart = 0;
        while (groupStart < cellCount) {
            // Find the end of the group of cells with equal value.
            long groupValueKey = sortedCells[groupStart] >> 20;
            int groupEnd = groupStart;
            while (groupEnd < cellCount && (sortedCells[groupEnd] >> 20) == groupValueKey) {
                groupEnd++;
            }

            // Union the row and column of every cell in the group.
            for (int position = groupStart; position < groupEnd; position++) {
                int flatIndex = (int) (sortedCells[position] & indexMask);
                int rowNode = flatIndex / columnCount;
                int columnNode = rowCount + flatIndex % columnCount;
                int rowRoot = findRoot(parent, rowNode);
                int columnRoot = findRoot(parent, columnNode);
                if (rowRoot != columnRoot) {
                    parent[rowRoot] = columnRoot;
                }
            }

            // Each component's rank is the max over its rows and columns of the previous best rank.
            for (int position = groupStart; position < groupEnd; position++) {
                int flatIndex = (int) (sortedCells[position] & indexMask);
                int rowIndex = flatIndex / columnCount;
                int columnIndex = flatIndex % columnCount;
                int root = findRoot(parent, rowIndex);
                int candidate = Math.max(rowBestRank[rowIndex], columnBestRank[columnIndex]);
                if (candidate > componentRank[root]) {
                    componentRank[root] = candidate;
                }
            }

            // Assign ranks and update row and column bests.
            for (int position = groupStart; position < groupEnd; position++) {
                int flatIndex = (int) (sortedCells[position] & indexMask);
                int rowIndex = flatIndex / columnCount;
                int columnIndex = flatIndex % columnCount;
                int newRank = componentRank[findRoot(parent, rowIndex)] + 1;
                answer[rowIndex][columnIndex] = newRank;
                rowBestRank[rowIndex] = newRank;
                columnBestRank[columnIndex] = newRank;
            }

            // Reset union-find state for the nodes touched by this group.
            for (int position = groupStart; position < groupEnd; position++) {
                int flatIndex = (int) (sortedCells[position] & indexMask);
                int rowNode = flatIndex / columnCount;
                int columnNode = rowCount + flatIndex % columnCount;
                parent[rowNode] = rowNode;
                parent[columnNode] = columnNode;
                componentRank[rowNode] = 0;
                componentRank[columnNode] = 0;
            }
            groupStart = groupEnd;
        }
        return answer;
    }

    // Iterative find with path halving.
    private static int findRoot(int[] parent, int node) {
        int current = node;
        while (parent[current] != current) {
            parent[current] = parent[parent[current]];
            current = parent[current];
        }
        return current;
    }
}
