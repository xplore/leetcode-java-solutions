package io.github.xplore.leetcode.p0552;

import java.util.*;
import java.math.*;

// Approach: DP over days with 6 states: (number of absences so far: 0 or 1) x (trailing consecutive lates: 0, 1 or 2).
// Time: O(n), Space: O(1).
public class Solution {
    public int checkRecord(int days) {
        final long mod = 1000000007L;
        // current[0..2] = no absences with 0, 1, 2 trailing lates; current[3..5] = one absence.
        long[] current = {1, 0, 0, 0, 0, 0};
        long[] next = new long[6];
        for (int day = 0; day < days; day++) {
            // Present on this day resets trailing lates; late extends them; absent moves to the 'one absence' states.
            long noAbsence = (current[0] + current[1] + current[2]) % mod;
            long oneAbsence = (current[3] + current[4] + current[5]) % mod;
            next[0] = noAbsence;
            next[1] = current[0];
            next[2] = current[1];
            next[3] = (noAbsence + oneAbsence) % mod;
            next[4] = current[3];
            next[5] = current[4];
            long[] swap = current;
            current = next;
            next = swap;
        }
        long total = 0;
        for (long count : current) total = (total + count) % mod;
        return (int) total;
    }
}
