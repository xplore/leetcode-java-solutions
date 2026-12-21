package io.github.xplore.leetcode.p1301;

import java.util.*;
import java.math.*;

// Approach: DP from the bottom-right corner: for each cell keep (best score, number of ways) from its three successors (down, right, diagonal). Rolling arrays keep only two rows.
// Time: O(n^2), Space: O(n).
import java.util.*;

public class Solution {
    public int[] pathsWithMaxScore(List<String> board) {
        final int MOD = 1_000_000_007;
        // best/ways = row below; nbest/nways = row being filled.
        int boardSize = board.size();
        int[] best = new int[boardSize + 1];
        int[] ways = new int[boardSize + 1];
        int[] nbest = new int[boardSize + 1];
        int[] nways = new int[boardSize + 1];
        // rows processed from bottom to top; index j in [0..n-1], j == n is a sentinel
        java.util.Arrays.fill(best, -1);
        for (int index = boardSize - 1; index >= 0; index--) {
            String row = board.get(index);
            nbest[boardSize] = -1;
            nways[boardSize] = 0;
            for (int innerIndex = boardSize - 1; innerIndex >= 0; innerIndex--) {
                char character = row.charAt(innerIndex);
                // Obstacle: unreachable.
                if (character == 'X') {
                    nbest[innerIndex] = -1;
                    nways[innerIndex] = 0;
                    continue;
                }
                int second = -1;
                long width = 0;
                // Start cell: score 0 with one way.
                if (index == boardSize - 1 && innerIndex == boardSize - 1) {
                    second = 0;
                    width = 1;
                } else {
                    // candidates: down (best[j]), right (nbest[j+1]), diagonal (best[j+1])
                    int firstBest = best[innerIndex], secondBest = nbest[innerIndex + 1], thirdBest = best[innerIndex + 1];
                    if (index == boardSize - 1) {
                        firstBest = -1;
                        thirdBest = -1;
                    }
                    int middle = Math.max(firstBest, Math.max(secondBest, thirdBest));
                    // Pick the highest score among reachable neighbours and add up their ways.
                    if (middle >= 0) {
                        second = middle;
                        if (firstBest == middle) width += ways[innerIndex];
                        if (secondBest == middle) width += nways[innerIndex + 1];
                        if (thirdBest == middle) width += ways[innerIndex + 1];
                        width %= MOD;
                        if (character != 'E') second += character - '0';
                    }
                }
                nbest[innerIndex] = second;
                nways[innerIndex] = (int) width;
            }
            // The current row becomes the 'row below' for the next iteration.
            int[] values = best; best = nbest; nbest = values;
            values = ways; ways = nways; nways = values;
        }
        // No path to the start.
        if (best[0] < 0) return new int[]{0, 0};
        return new int[]{best[0], ways[0]};
    }
}
