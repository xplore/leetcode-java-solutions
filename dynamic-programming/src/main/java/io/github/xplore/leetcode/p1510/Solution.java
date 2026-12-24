package io.github.xplore.leetcode.p1510;

import java.util.*;
import java.math.*;

// Approach: Bottom-up game DP. A pile size is winning if some square removal leads to a losing pile size for the opponent.
// Time: O(n * sqrt(n)), Space: O(n)
public class Solution {
    public boolean winnerSquareGame(int n) {
        int stoneTotal = n;
        // isWinning[count] is true when the player to move with count stones can force a win
        boolean[] isWinning = new boolean[stoneTotal + 1];

        for (int stoneCount = 1; stoneCount <= stoneTotal; stoneCount++) {
            // Try every square number removal; one move into a losing state is enough
            for (int root = 1; root * root <= stoneCount; root++) {
                if (!isWinning[stoneCount - root * root]) {
                    isWinning[stoneCount] = true;
                    break;
                }
            }
        }
        // The first player is Alice, so her result is the state of the full pile
        return isWinning[stoneTotal];
    }
}
