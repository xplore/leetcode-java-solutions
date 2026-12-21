package io.github.xplore.leetcode.p0052;

import java.util.*;
import java.math.*;

// Approach: bitmask backtracking that only counts solutions.
// By symmetry we only place the first-row queen in the left half and double the count (plus the middle column when n is odd).
// Time: O(n!) worst case, Space: O(n).
public class Solution {
    public int totalNQueens(int queenCount) {
        int mask = (1 << queenCount) - 1;
        int count = 0;
        // First queen in the left half of the first row; mirror solutions are counted by doubling.
        for (int column = 0; column < queenCount / 2; column++) {
            int bit = 1 << column;
            count += search(mask, bit, bit << 1, bit >>> 1);
        }
        count *= 2;
        // Odd board: the middle column has no mirror image, add it once.
        if (queenCount % 2 != 0) {
            int bit = 1 << (queenCount / 2);
            count += search(mask, bit, bit << 1, bit >>> 1);
        }
        return count;
    }
    private int search(int mask, int columns, int left, int right) {
        // All columns filled: one valid arrangement.
        if (columns == mask) return 1;
        // Free columns in this row.
        int available = mask & ~(columns | left | right);
        int count = 0;
        while (available != 0) {
            // Choose the lowest free column and recurse with updated masks.
            int bit = available & -available;
            available -= bit;
            count += search(mask, columns | bit, (left | bit) << 1, (right | bit) >>> 1);
        }
        return count;
    }
}
