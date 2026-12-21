package io.github.xplore.leetcode.p0036;

import java.util.*;
import java.math.*;

// Approach: track which digits are used in each row, column and 3x3 box using bitmasks.
// If a digit is already present in any of the three masks the board is invalid.
// Time: O(81) = O(1), Space: O(1).
public class Solution {
    public boolean isValidSudoku(char[][] board) {
        // Bitmask per row, column and box (bit d set means digit d+1 is used).
        int[] rows = new int[9], columns = new int[9], boxes = new int[9];
        for (int row = 0; row < 9; row++) {
            for (int column = 0; column < 9; column++) {
                if (board[row][column] == '.') continue;
                // Bit for the current digit.
                int bit = 1 << (board[row][column] - '1');
                // Index of the 3x3 box containing this cell.
                int box = row / 3 * 3 + column / 3;
                // Digit already used in this row, column or box: invalid.
                if (((rows[row] | columns[column] | boxes[box]) & bit) != 0) return false;
                // Mark the digit as used.
                rows[row] |= bit;
                columns[column] |= bit;
                boxes[box] |= bit;
            }
        }
        return true;
    }
}
