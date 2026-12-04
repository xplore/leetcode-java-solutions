package io.github.xplore.leetcode.p0052;

import java.util.*;
import java.math.*;

public class Solution {
    public int totalNQueens(int n) {
        int mask = (1 << n) - 1;
        int count = 0;
        for (int column = 0; column < n / 2; column++) {
            int bit = 1 << column;
            count += search(mask, bit, bit << 1, bit >>> 1);
        }
        count *= 2;
        if (n % 2 != 0) {
            int bit = 1 << (n / 2);
            count += search(mask, bit, bit << 1, bit >>> 1);
        }
        return count;
    }
    private int search(int mask, int columns, int left, int right) {
        if (columns == mask) return 1;
        int available = mask & ~(columns | left | right);
        int count = 0;
        while (available != 0) {
            int bit = available & -available;
            available -= bit;
            count += search(mask, columns | bit, (left | bit) << 1, (right | bit) >>> 1);
        }
        return count;
    }
}
