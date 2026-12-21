package io.github.xplore.leetcode.p0754;

import java.util.*;
import java.math.*;

// Approach: math. Find the smallest k with 1 + 2 + ... + k >= |target| and the same parity as the target (the extra can be flipped by changing the sign of some step).
// Time: O(sqrt target), Space: O(1).
public class Solution {
    public int reachNumber(int target) {
        long distance = Math.abs((long) target);
        // Smallest k with k(k+1)/2 >= |target| (quadratic formula).
        int moves = (int) Math.ceil((Math.sqrt(8.0 * distance + 1) - 1) / 2);
        long sum = (long) moves * (moves + 1) / 2;
        // The overshoot must be even so that flipping a step's sign can fix it.
        while (sum < distance || ((sum - distance) & 1) != 0) sum += ++moves;
        return moves;
    }
}
