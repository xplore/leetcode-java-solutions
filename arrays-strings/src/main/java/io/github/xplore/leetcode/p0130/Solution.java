package io.github.xplore.leetcode.p0130;

import java.util.*;
import java.math.*;

// Approach: BFS from every 'O' on the border, marking reachable 'O's as '#'.
// After that, remaining 'O's are surrounded and flip to 'X'; '#' becomes 'O' again.
// Time: O(m*n), Space: O(m*n).
public class Solution {
    public void solve(char[][] board) {
        int rows = board.length, columns = board[0].length;
        int[] queue = new int[rows * columns];
        int head = 0, tail = 0;
        // Seed the queue with border 'O' cells.
        for (int rowIndex = 0; rowIndex < rows; rowIndex++) {
            for (int columnIndex = 0; columnIndex < columns; columnIndex++) {
                if ((rowIndex == 0 || rowIndex == rows - 1 || columnIndex == 0 || columnIndex == columns - 1) && board[rowIndex][columnIndex] == 'O') {
                    board[rowIndex][columnIndex] = '#';
                    queue[tail++] = rowIndex * columns + columnIndex;
                }
            }
        }
        // Directions as pairs (0,1)... via consecutive entries: up, right, down, left.
        int[] directions = {-1, 0, 1, 0, -1};
        // Flood fill from the border.
        while (head < tail) {
            int cell = queue[head++], row = cell / columns, column = cell % columns;
            for (int direction = 0; direction < 4; direction++) {
                int nextRow = row + directions[direction], nextColumn = column + directions[direction + 1];
                if (nextRow >= 0 && nextRow < rows && nextColumn >= 0 && nextColumn < columns && board[nextRow][nextColumn] == 'O') {
                    board[nextRow][nextColumn] = '#';
                    queue[tail++] = nextRow * columns + nextColumn;
                }
            }
        }
        // Restore '#' cells to 'O' and flip the rest to 'X'.
        for (char[] row : board) {
            for (int columnIndex = 0; columnIndex < columns; columnIndex++) row[columnIndex] = row[columnIndex] == '#' ? 'O' : 'X';
        }
    }
}
