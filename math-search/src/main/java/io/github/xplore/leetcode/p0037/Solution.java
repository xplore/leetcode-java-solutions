package io.github.xplore.leetcode.p0037;

import java.util.*;
import java.math.*;

public class Solution {
    public void solveSudoku(char[][] board) {
        int[] rows = new int[9], columns = new int[9], boxes = new int[9];
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] == '.') continue;
                int bit = 1 << (board[r][c] - '1');
                rows[r] |= bit;
                columns[c] |= bit;
                boxes[r / 3 * 3 + c / 3] |= bit;
            }
        }
        fill(board, rows, columns, boxes);
    }
    private boolean fill(char[][] board, int[] rows, int[] columns, int[] boxes) {
        int bestRow = -1, bestColumn = -1, candidates = 0, smallest = 10;
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] != '.') continue;
                int mask = 511 & ~(rows[r] | columns[c] | boxes[r / 3 * 3 + c / 3]);
                int count = Integer.bitCount(mask);
                if (count == 0) return false;
                if (count < smallest) {
                    smallest = count;
                    bestRow = r;
                    bestColumn = c;
                    candidates = mask;
                }
            }
        }
        if (bestRow == -1) return true;
        int box = bestRow / 3 * 3 + bestColumn / 3;
        while (candidates != 0) {
            int bit = candidates & -candidates;
            candidates -= bit;
            board[bestRow][bestColumn] = (char) ('1' + Integer.numberOfTrailingZeros(bit));
            rows[bestRow] |= bit;
            columns[bestColumn] |= bit;
            boxes[box] |= bit;
            if (fill(board, rows, columns, boxes)) return true;
            rows[bestRow] ^= bit;
            columns[bestColumn] ^= bit;
            boxes[box] ^= bit;
            board[bestRow][bestColumn] = '.';
        }
        return false;
    }
}
