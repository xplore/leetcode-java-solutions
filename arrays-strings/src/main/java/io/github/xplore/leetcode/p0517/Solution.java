package io.github.xplore.leetcode.p0517;

import java.util.*;
import java.math.*;

public class Solution {
    public int findMinMoves(int[] machines) {
        int total = 0;
        for (int load : machines) total += load;
        if (total % machines.length != 0) return -1;
        int average = total / machines.length;
        int balance = 0, moves = 0;
        for (int load : machines) {
            int surplus = load - average;
            balance += surplus;
            moves = Math.max(moves, Math.max(Math.abs(balance), surplus));
        }
        return moves;
    }
}
