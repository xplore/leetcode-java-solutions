package io.github.xplore.leetcode.p0754;

import java.util.*;
import java.math.*;

public class Solution {
    public int reachNumber(int target) {
        long t = Math.abs((long) target);
        int moves = (int) Math.ceil((Math.sqrt(8.0 * t + 1) - 1) / 2);
        long sum = (long) moves * (moves + 1) / 2;
        while (sum < t || ((sum - t) & 1) != 0) sum += ++moves;
        return moves;
    }
}
