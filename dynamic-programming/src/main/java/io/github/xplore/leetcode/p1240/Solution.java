package io.github.xplore.leetcode.p1240;

import java.util.*;
import java.math.*;

// Approach: backtracking: always fill the lowest column of the skyline with a square of the largest allowed size down to 1, pruning branches that already use too many squares.
// Time: exponential (small grid), Space: O(width).
public class Solution {
    private int best;

    public int tilingRectangle(int count, int otherCount) {
        // Make the first side the smaller one.
        if (count > otherCount) {
            int target = count;
            count = otherCount;
            otherCount = target;
        }
        // A square needs exactly one tile.
        if (count == otherCount) {
            return 1;
        }
        // Worst case: every cell is its own square.
        best = count * otherCount;
        dfs(new int[otherCount], count, otherCount, 0);
        return best;
    }

    private void dfs(int[] values, int count, int otherCount, int cnt) {
        // Prune: already no better than the best.
        if (cnt >= best) {
            return;
        }
        // Find the lowest column of the skyline (leftmost on ties).
        int idx = 0;
        int minH = values[0];
        for (int otherIndex = 1; otherIndex < otherCount; otherIndex++) {
            if (values[otherIndex] < minH) {
                minH = values[otherIndex];
                idx = otherIndex;
            }
        }
        // Whole rectangle filled: record the new best.
        if (minH == count) {
            best = cnt;
            return;
        }
        // Width of the flat segment at the lowest height.
        int len = 0;
        while (idx + len < otherCount && values[idx + len] == minH) {
            len++;
        }
        // Largest square that fits here.
        int maxSide = Math.min(len, count - minH);
        for (int sum = maxSide; sum >= 1; sum--) {
            // Place a square, recurse, then undo.
            for (int index = 0; index < sum; index++) {
                values[idx + index] += sum;
            }
            dfs(values, count, otherCount, cnt + 1);
            for (int index = 0; index < sum; index++) {
                values[idx + index] -= sum;
            }
        }
    }
}
