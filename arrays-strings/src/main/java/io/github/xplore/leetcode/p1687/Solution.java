package io.github.xplore.leetcode.p1687;

import java.util.*;
import java.math.*;

// Approach: dp over prefixes; dp[end] = min over valid start of dp[start] + portChanges + 2.
// Split cost into prefix terms so a monotonic deque gives the best start in amortized O(1).
// Time: O(n), Space: O(n)
public class Solution {
    public int boxDelivering(int[][] boxes, int portsCount, int maxBoxes, int maxWeight) {
        int boxCount = boxes.length;

        // prefixWeight[index] = total weight of first index boxes
        // prefixChanges[index] = number of adjacent port changes among first index boxes
        long[] prefixWeight = new long[boxCount + 1];
        int[] prefixChanges = new int[boxCount + 1];
        for (int boxIndex = 1; boxIndex <= boxCount; boxIndex++) {
            prefixWeight[boxIndex] = prefixWeight[boxIndex - 1] + boxes[boxIndex - 1][1];
            if (boxIndex >= 2) {
                int changed = boxes[boxIndex - 1][0] != boxes[boxIndex - 2][0] ? 1 : 0;
                prefixChanges[boxIndex] = prefixChanges[boxIndex - 1] + changed;
            }
        }

        // minTrips[end] = minimum trips to deliver first end boxes
        int[] minTrips = new int[boxCount + 1];
        // candidateValue(start) = minTrips[start] - prefixChanges[start + 1]
        int[] candidateValue = new int[boxCount + 1];
        int[] deque = new int[boxCount + 1];
        int head = 0;
        int tail = 0;
        deque[tail++] = 0;
        candidateValue[0] = 0 - prefixChanges[1 <= boxCount ? 1 : 0];

        for (int end = 1; end <= boxCount; end++) {
            // drop starts that violate box count or weight limit
            while (head < tail
                    && (end - deque[head] > maxBoxes
                    || prefixWeight[end] - prefixWeight[deque[head]] > maxWeight)) {
                head++;
            }

            // best start is at the front of the deque
            minTrips[end] = candidateValue[deque[head]] + prefixChanges[end] + 2;

            // insert end as a future start, keeping candidate values increasing
            if (end < boxCount) {
                candidateValue[end] = minTrips[end] - prefixChanges[end + 1];
                while (head < tail && candidateValue[deque[tail - 1]] >= candidateValue[end]) {
                    tail--;
                }
                deque[tail++] = end;
            }
        }

        // answer is the cost for all boxes
        return minTrips[boxCount];
    }
}
