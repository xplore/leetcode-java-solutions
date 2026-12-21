package io.github.xplore.leetcode.p0037;

import java.util.*;
import java.math.*;

// Approach: backtracking with bitmasks and the 'most constrained cell first' heuristic.
// We store used digits per row/column/box as bitmasks, always pick the empty cell with the fewest candidates and try each one,
// undoing the choice if it leads to a dead end.
// Time: exponential worst case but very fast in practice, Space: O(1).
public class Solution {
    public void solveSudoku(char[][] board) {
        // Bitmask of digits already used in each row, column and 3x3 box.
        int[] rows = new int[9], columns = new int[9], boxes = new int[9];
        for (int rowIndex = 0; rowIndex < 9; rowIndex++) {
            for (int columnIndex = 0; columnIndex < 9; columnIndex++) {
                if (board[rowIndex][columnIndex] == '.') continue;
                int bit = 1 << (board[rowIndex][columnIndex] - '1');
                rows[rowIndex] |= bit;
                columns[columnIndex] |= bit;
                boxes[rowIndex / 3 * 3 + columnIndex / 3] |= bit;
            }
        }
        // Solve the puzzle recursively.
        fill(board, rows, columns, boxes);
    }
    private boolean fill(char[][] board, int[] rows, int[] columns, int[] boxes) {
        // Find the empty cell with the fewest possible digits.
        int bestRow = -1, bestColumn = -1, candidates = 0, smallest = 10;
        for (int rowIndex = 0; rowIndex < 9; rowIndex++) {
            for (int columnIndex = 0; columnIndex < 9; columnIndex++) {
                if (board[rowIndex][columnIndex] != '.') continue;
                // Candidate digits = digits not used in the row, column or box.
                int mask = 511 & ~(rows[rowIndex] | columns[columnIndex] | boxes[rowIndex / 3 * 3 + columnIndex / 3]);
                int count = Integer.bitCount(mask);
                // An empty cell with no candidates: dead end, backtrack.
                if (count == 0) return false;
                if (count < smallest) {
                    smallest = count;
                    bestRow = rowIndex;
                    bestColumn = columnIndex;
                    candidates = mask;
                }
            }
        }
        // No empty cell left: solved.
        if (bestRow == -1) return true;
        int box = bestRow / 3 * 3 + bestColumn / 3;
        // Try each candidate digit for the chosen cell (lowest set bit first).
        while (candidates != 0) {
            int bit = candidates & -candidates;
            candidates -= bit;
            // Place the digit and mark it used.
            board[bestRow][bestColumn] = (char) ('1' + Integer.numberOfTrailingZeros(bit));
            rows[bestRow] |= bit;
            columns[bestColumn] |= bit;
            boxes[box] |= bit;
            // Recurse; if it fails, undo the placement and try the next digit.
            if (fill(board, rows, columns, boxes)) return true;
            rows[bestRow] ^= bit;
            columns[bestColumn] ^= bit;
            boxes[box] ^= bit;
            board[bestRow][bestColumn] = '.';
        }
        return false;
    }
}
