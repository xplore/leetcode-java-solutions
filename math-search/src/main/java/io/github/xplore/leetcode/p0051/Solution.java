package io.github.xplore.leetcode.p0051;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        search(n, 0, 0, 0, 0, new int[n], result);
        return result;
    }
    private void search(int n, int row, int columns, int left, int right,
                        int[] placement, List<List<String>> result) {
        if (row == n) {
            List<String> board = new ArrayList<>(n);
            char[] line = new char[n];
            Arrays.fill(line, '.');
            for (int column : placement) {
                line[column] = 'Q';
                board.add(new String(line));
                line[column] = '.';
            }
            result.add(board);
            return;
        }
        int available = ((1 << n) - 1) & ~(columns | left | right);
        while (available != 0) {
            int bit = available & -available;
            available -= bit;
            placement[row] = Integer.numberOfTrailingZeros(bit);
            search(n, row + 1, columns | bit, (left | bit) << 1,
                   (right | bit) >>> 1, placement, result);
        }
    }
}
