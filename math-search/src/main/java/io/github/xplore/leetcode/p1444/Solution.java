package io.github.xplore.leetcode.p1444;

import java.util.*;
import java.math.*;

// Approach: Suffix apple counts let us test whether a sub-rectangle holds an apple in O(1).
// ways[row][column] counts ways to cut the bottom-right piece starting there with the cuts remaining; build up one cut at a time.
// Time: O(k * rows * columns * (rows + columns)), Space: O(rows * columns)
public class Solution {
    public int ways(String[] pizza, int k) {
        final int modulo = 1_000_000_007;
        int rowCount = pizza.length;
        int columnCount = pizza[0].length();
        int pieceCount = k;

        // appleCount[row][column] = apples in the rectangle from (row, column) to the bottom-right corner
        int[][] appleCount = new int[rowCount + 1][columnCount + 1];
        for (int rowIndex = rowCount - 1; rowIndex >= 0; rowIndex--) {
            for (int columnIndex = columnCount - 1; columnIndex >= 0; columnIndex--) {
                int appleHere = pizza[rowIndex].charAt(columnIndex) == 'A' ? 1 : 0;
                appleCount[rowIndex][columnIndex] = appleHere + appleCount[rowIndex + 1][columnIndex]
                        + appleCount[rowIndex][columnIndex + 1] - appleCount[rowIndex + 1][columnIndex + 1];
            }
        }

        // One piece left: valid when the rectangle contains at least one apple
        int[][] ways = new int[rowCount][columnCount];
        for (int rowIndex = 0; rowIndex < rowCount; rowIndex++) {
            for (int columnIndex = 0; columnIndex < columnCount; columnIndex++) {
                ways[rowIndex][columnIndex] = appleCount[rowIndex][columnIndex] > 0 ? 1 : 0;
            }
        }

        for (int piece = 2; piece <= pieceCount; piece++) {
            int[][] nextWays = new int[rowCount][columnCount];
            for (int rowIndex = 0; rowIndex < rowCount; rowIndex++) {
                for (int columnIndex = 0; columnIndex < columnCount; columnIndex++) {
                    long total = 0;
                    // Horizontal cut: the top part rows [rowIndex, cutRow) must hold an apple
                    for (int cutRow = rowIndex + 1; cutRow < rowCount; cutRow++) {
                        if (appleCount[rowIndex][columnIndex] - appleCount[cutRow][columnIndex] > 0) {
                            total += ways[cutRow][columnIndex];
                        }
                    }
                    // Vertical cut: the left part columns [columnIndex, cutColumn) must hold an apple
                    for (int cutColumn = columnIndex + 1; cutColumn < columnCount; cutColumn++) {
                        if (appleCount[rowIndex][columnIndex] - appleCount[rowIndex][cutColumn] > 0) {
                            total += ways[rowIndex][cutColumn];
                        }
                    }
                    nextWays[rowIndex][columnIndex] = (int) (total % modulo);
                }
            }
            ways = nextWays;
        }
        return ways[0][0];
    }
}
