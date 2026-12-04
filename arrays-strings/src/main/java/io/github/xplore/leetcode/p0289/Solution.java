package io.github.xplore.leetcode.p0289;

import java.util.*;
import java.math.*;

public class Solution {
    public void gameOfLife(int[][] board) {
        int rows = board.length, columns = board[0].length;
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                int neighbors = 0;
                for (int r = Math.max(0, row - 1); r <= Math.min(rows - 1, row + 1); r++) {
                    for (int c = Math.max(0, column - 1); c <= Math.min(columns - 1, column + 1); c++) {
                        if (r != row || c != column) neighbors += board[r][c] & 1;
                    }
                }
                if (neighbors == 3 || (neighbors == 2 && (board[row][column] & 1) == 1)) {
                    board[row][column] |= 2;
                }
            }
        }
        for (int[] row : board) for (int column = 0; column < columns; column++) row[column] >>= 1;
    }
}
