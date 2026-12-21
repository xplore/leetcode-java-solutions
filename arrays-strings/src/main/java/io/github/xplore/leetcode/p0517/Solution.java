package io.github.xplore.leetcode.p0517;

import java.util.*;
import java.math.*;

// Approach: the answer is the largest of the cumulative imbalance and the largest single surplus (a machine can only pass one dress per move in each direction).
// Time: O(n), Space: O(1).
public class Solution {
    public int findMinMoves(int[] machines) {
        int total = 0;
        for (int load : machines) total += load;
        // Total must divide evenly among machines.
        if (total % machines.length != 0) return -1;
        int average = total / machines.length;
        int balance = 0, moves = 0;
        for (int load : machines) {
            int surplus = load - average;
            balance += surplus;
            // Moves needed: max of the net flow across this point and the machine's own surplus.
            moves = Math.max(moves, Math.max(Math.abs(balance), surplus));
        }
        return moves;
    }
}
