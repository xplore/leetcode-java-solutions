package io.github.xplore.leetcode.p0051;

import java.util.*;
import java.math.*;

// Approach: backtracking with bitmasks.
// For each row we compute the columns not attacked by earlier queens (columns, and the two diagonals shifted each row)
// and try each free column.
// Time: O(n!) in the worst case, Space: O(n).
import java.util.*;
public class Solution {
    public List<List<String>> solveNQueens(int boardSize) {
        List<List<String>> result = new ArrayList<>();
        search(boardSize, 0, 0, 0, 0, new int[boardSize], result);
        return result;
    }
    private void search(int boardSize, int row, int columns, int left, int right,
                        int[] placement, List<List<String>> result) {
        // All rows filled: build the board from the stored columns.
        if (row == boardSize) {
            List<String> board = new ArrayList<>(boardSize);
            char[] line = new char[boardSize];
            Arrays.fill(line, '.');
            for (int column : placement) {
                line[column] = 'Q';
                board.add(new String(line));
                line[column] = '.';
            }
            result.add(board);
            return;
        }
        // Bits set = columns that are free (not in the same column or either diagonal as a queen).
        int available = ((1 << boardSize) - 1) & ~(columns | left | right);
        while (available != 0) {
            // Take the lowest free column.
            int bit = available & -available;
            available -= bit;
            placement[row] = Integer.numberOfTrailingZeros(bit);
            // Shift diagonal masks as we move to the next row.
            search(boardSize, row + 1, columns | bit, (left | bit) << 1,
                   (right | bit) >>> 1, placement, result);
        }
    }
}
