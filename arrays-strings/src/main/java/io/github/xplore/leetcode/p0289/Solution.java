package io.github.xplore.leetcode.p0289;

import java.util.*;
import java.math.*;

// Approach: in-place update using two bits per cell: bit 0 = current state, bit 1 = next state.
// After computing all next states, shift right by one bit.
// Time: O(m*n), Space: O(1).
public class Solution {
    public void gameOfLife(int[][] board) {
        int rows = board.length, columns = board[0].length;
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                // Count live neighbours using only the current-state bit.
                int neighbors = 0;
                for (int rowIndex = Math.max(0, row - 1); rowIndex <= Math.min(rows - 1, row + 1); rowIndex++) {
                    for (int columnIndex = Math.max(0, column - 1); columnIndex <= Math.min(columns - 1, column + 1); columnIndex++) {
                        if (rowIndex != row || columnIndex != column) neighbors += board[rowIndex][columnIndex] & 1;
                    }
                }
                // Rules: 3 neighbours, or 2 neighbours and alive now -> alive next.
                if (neighbors == 3 || (neighbors == 2 && (board[row][column] & 1) == 1)) {
                    board[row][column] |= 2;
                }
            }
        }
        // Move the next state into place.
        for (int[] row : board) for (int column = 0; column < columns; column++) row[column] >>= 1;
    }
}
