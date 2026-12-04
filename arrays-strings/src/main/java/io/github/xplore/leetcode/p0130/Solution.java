package io.github.xplore.leetcode.p0130;

import java.util.*;
import java.math.*;

public class Solution {
    public void solve(char[][] board) {
        int rows = board.length, columns = board[0].length;
        int[] queue = new int[rows * columns];
        int head = 0, tail = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                if ((r == 0 || r == rows - 1 || c == 0 || c == columns - 1) && board[r][c] == 'O') {
                    board[r][c] = '#';
                    queue[tail++] = r * columns + c;
                }
            }
        }
        int[] directions = {-1, 0, 1, 0, -1};
        while (head < tail) {
            int cell = queue[head++], r = cell / columns, c = cell % columns;
            for (int d = 0; d < 4; d++) {
                int nr = r + directions[d], nc = c + directions[d + 1];
                if (nr >= 0 && nr < rows && nc >= 0 && nc < columns && board[nr][nc] == 'O') {
                    board[nr][nc] = '#';
                    queue[tail++] = nr * columns + nc;
                }
            }
        }
        for (char[] row : board) {
            for (int c = 0; c < columns; c++) row[c] = row[c] == '#' ? 'O' : 'X';
        }
    }
}
