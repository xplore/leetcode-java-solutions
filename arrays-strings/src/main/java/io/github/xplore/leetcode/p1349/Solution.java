package io.github.xplore.leetcode.p1349;

import java.util.*;
import java.math.*;

// Approach: row-by-row DP over bitmasks of seated students. A row mask is valid if it uses only good seats and no two adjacent; it is compatible with the previous row if nobody is diagonally adjacent.
// Time: O(rows * 4^cols), Space: O(2^cols).
import java.util.*;

public class Solution {
    public int maxStudents(char[][] seats) {
        int seatCount = seats.length, columnCount = seats[0].length;
        int sum = 1 << columnCount;
        // popCount[mask] = number of students in the mask.
        int[] popCount = new int[sum];
        for (int otherSum = 1; otherSum < sum; otherSum++) popCount[otherSum] = popCount[otherSum >> 1] + (otherSum & 1);
        int[] memo = new int[sum], nextMemo = new int[sum];
        Arrays.fill(memo, -1);
        memo[0] = 0;
        for (int seatIndex = 0; seatIndex < seatCount; seatIndex++) {
            // Good seats of this row as a bitmask.
            int isValid = 0;
            for (int columnIndex = 0; columnIndex < columnCount; columnIndex++) if (seats[seatIndex][columnIndex] == '.') isValid |= 1 << columnIndex;
            Arrays.fill(nextMemo, -1);
            for (int otherSum = 0; otherSum < sum; otherSum++) {
                // Skip masks using broken seats or adjacent students.
                if ((otherSum & ~isValid) != 0 || (otherSum & (otherSum >> 1)) != 0) continue;
                int best = -1;
                for (int position = 0; position < sum; position++) {
                    if (memo[position] < 0 || memo[position] <= best) continue;
                    // Check no one in the previous row sits at a diagonal.
                    if ((otherSum & (position >> 1)) != 0 || (otherSum & (position << 1)) != 0) continue;
                    best = memo[position];
                }
                // Add this row's students to the best previous result.
                if (best >= 0) nextMemo[otherSum] = best + popCount[otherSum];
            }
            int[] values = memo; memo = nextMemo; nextMemo = values;
        }
        int right = 0;
        for (int toNode : memo) if (toNode > right) right = toNode;
        return right;
    }
}
