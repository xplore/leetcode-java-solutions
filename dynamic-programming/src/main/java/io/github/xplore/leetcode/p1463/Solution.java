package io.github.xplore.leetcode.p1463;

import java.util.*;
import java.math.*;

// Approach: Move both robots down one row at a time. State is (column of robot one, column of robot two).
// Each robot moves to one of three columns in the next row; a cell shared by both robots is counted once.
// Time: O(rowCount * columnCount^2 * 9), Space: O(columnCount^2)
import java.util.*;

public class Solution {
    public int cherryPickup(int[][] grid) {
        int rowCount = grid.length;
        int columnCount = grid[0].length;
        int unreachable = -1;
        int[][] previousRow = new int[columnCount][columnCount];
        int[][] currentRow = new int[columnCount][columnCount];
        for (int[] states : previousRow) {
            Arrays.fill(states, unreachable);
        }
        // start: robot one at the top-left corner, robot two at the top-right corner
        previousRow[0][columnCount - 1] = grid[0][0] + grid[0][columnCount - 1];
        for (int rowIndex = 1; rowIndex < rowCount; rowIndex++) {
            for (int firstColumn = 0; firstColumn < columnCount; firstColumn++) {
                for (int secondColumn = 0; secondColumn < columnCount; secondColumn++) {
                    // best earlier total over the 9 pairs of moves that reach this state
                    int bestBefore = unreachable;
                    for (int firstShift = -1; firstShift <= 1; firstShift++) {
                        int firstBefore = firstColumn + firstShift;
                        if (firstBefore < 0 || firstBefore >= columnCount) {
                            continue;
                        }
                        for (int secondShift = -1; secondShift <= 1; secondShift++) {
                            int secondBefore = secondColumn + secondShift;
                            if (secondBefore < 0 || secondBefore >= columnCount) {
                                continue;
                            }
                            bestBefore = Math.max(bestBefore, previousRow[firstBefore][secondBefore]);
                        }
                    }
                    if (bestBefore < 0) {
                        currentRow[firstColumn][secondColumn] = unreachable;
                        continue;
                    }
                    // collect cherries from the new cells, counting a shared cell once
                    int gained = grid[rowIndex][firstColumn];
                    if (firstColumn != secondColumn) {
                        gained += grid[rowIndex][secondColumn];
                    }
                    currentRow[firstColumn][secondColumn] = bestBefore + gained;
                }
            }
            int[][] swapRow = previousRow;
            previousRow = currentRow;
            currentRow = swapRow;
        }
        // best total over all ending column pairs in the last row
        int mostCherries = 0;
        for (int firstColumn = 0; firstColumn < columnCount; firstColumn++) {
            for (int secondColumn = 0; secondColumn < columnCount; secondColumn++) {
                mostCherries = Math.max(mostCherries, previousRow[firstColumn][secondColumn]);
            }
        }
        return mostCherries;
    }
}
