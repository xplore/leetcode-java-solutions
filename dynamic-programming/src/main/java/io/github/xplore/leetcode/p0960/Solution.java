package io.github.xplore.leetcode.p0960;

import java.util.*;
import java.math.*;

// Approach: longest increasing subsequence over columns, where column j may follow column i if every row has chars[i] <= chars[j].
// The answer is columns minus the longest chain kept.
// Time: O(n * m^2), Space: O(m).
public class Solution {
    public int minDeletionSize(String[] strs) {
        int strsLength = strs.length, columnCount = strs[0].length();
        char[][] board = new char[strsLength][];
        for (int strsIndex = 0; strsIndex < strsLength; strsIndex++) board[strsIndex] = strs[strsIndex].toCharArray();
        int[] memo = new int[columnCount];
        int best = 0;
        for (int columnIndex = 0; columnIndex < columnCount; columnIndex++) {
            memo[columnIndex] = 1;
            for (int index = 0; index < columnIndex; index++) {
                if (memo[index] + 1 <= memo[columnIndex]) continue;
                // Column index can precede columnIndex only if it is not larger in any row.
                boolean isValid = true;
                for (int strsIndex = 0; strsIndex < strsLength; strsIndex++) {
                    if (board[strsIndex][index] > board[strsIndex][columnIndex]) {
                        isValid = false;
                        break;
                    }
                }
                if (isValid) memo[columnIndex] = memo[index] + 1;
            }
            if (memo[columnIndex] > best) best = memo[columnIndex];
        }
        return columnCount - best;
    }
}
