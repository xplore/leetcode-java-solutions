package io.github.xplore.leetcode.p0782;

import java.util.*;
import java.math.*;

// Approach: validate the board has the chessboard structure (rows/columns are two complementary patterns with balanced counts), then count the swaps
// needed to match the alternating pattern for rows and columns.
// Time: O(n^2), Space: O(1).
public class Solution {
    public int movesToChessboard(int[][] board) {
        int rowCount = board.length;
        int rowSum = 0, colSum = 0, rowSwap = 0, colSwap = 0;
        for (int rowIndex = 0; rowIndex < rowCount; rowIndex++) {
            for (int innerIndex = 0; innerIndex < rowCount; innerIndex++) {
                // Every 2x2 rectangle must have an even number of ones (otherwise impossible).
                if ((board[0][0] ^ board[rowIndex][0] ^ board[0][innerIndex] ^ board[rowIndex][innerIndex]) == 1) {
                    return -1;
                }
            }
        }
        for (int rowIndex = 0; rowIndex < rowCount; rowIndex++) {
            rowSum += board[0][rowIndex];
            colSum += board[rowIndex][0];
            if (board[rowIndex][0] == rowIndex % 2) {
                rowSwap++;
            }
            if (board[0][rowIndex] == rowIndex % 2) {
                colSwap++;
            }
        }
        // Each of the two patterns must appear about half the time.
        if (rowSum != rowCount / 2 && rowSum != (rowCount + 1) / 2) {
            return -1;
        }
        if (colSum != rowCount / 2 && colSum != (rowCount + 1) / 2) {
            return -1;
        }
        if ((rowCount & 1) == 1) {
            if ((colSwap & 1) == 1) {
                colSwap = rowCount - colSwap;
            }
            if ((rowSwap & 1) == 1) {
                rowSwap = rowCount - rowSwap;
            }
        } else {
            colSwap = Math.min(rowCount - colSwap, colSwap);
            rowSwap = Math.min(rowCount - rowSwap, rowSwap);
        }
        return (colSwap + rowSwap) / 2;
    }
}
