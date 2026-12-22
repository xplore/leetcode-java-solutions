package io.github.xplore.leetcode.p1406;

import java.util.*;
import java.math.*;

// Approach: Work backwards computing the best score difference the player to move can achieve.
// The difference at a position is the best of taking 1..3 stones minus the opponent's difference afterwards.
// Time: O(n), Space: O(1) using a rolling window of 4 values
public class Solution {
    public String stoneGameIII(int[] stoneValue) {
        int stoneCount = stoneValue.length;
        // bestDifference[position % 4] holds the best lead for the mover starting at position
        int[] bestDifference = new int[4];

        for (int position = stoneCount - 1; position >= 0; position--) {
            int takenSum = 0;
            int bestLead = Integer.MIN_VALUE;
            // Try taking one, two or three stones
            for (int takeCount = 1; takeCount <= 3 && position + takeCount <= stoneCount; takeCount++) {
                takenSum += stoneValue[position + takeCount - 1];
                bestLead = Math.max(bestLead, takenSum - bestDifference[(position + takeCount) % 4]);
            }
            bestDifference[position % 4] = bestLead;
        }

        // Decide the winner from the starting lead
        int finalLead = bestDifference[0];
        if (finalLead > 0) {
            return "Alice";
        }
        if (finalLead < 0) {
            return "Bob";
        }
        return "Tie";
    }
}
