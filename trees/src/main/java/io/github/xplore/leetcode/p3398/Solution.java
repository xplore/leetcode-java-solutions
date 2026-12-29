package io.github.xplore.leetcode.p3398;

import java.util.*;
import java.math.*;

// Approach: Binary search on the answer (max allowed run length). For length 1 compare against the two
// alternating patterns; for length >= 2 a run of length L needs L / (maxRun + 1) flips.
// Time: O(n log n), Space: O(1)
public class Solution {
    public int minLength(String s, int numOps) {
        String binaryText = s;
        int textLength = binaryText.length();

        // Binary search over the allowed maximum run length in [1, textLength]
        int lowLength = 1;
        int highLength = textLength;
        while (lowLength < highLength) {
            int middleLength = (lowLength + highLength) >>> 1;
            if (canAchieve(binaryText, textLength, middleLength, numOps)) {
                highLength = middleLength;
            } else {
                lowLength = middleLength + 1;
            }
        }
        return lowLength;
    }

    private boolean canAchieve(String binaryText, int textLength, int maxRunLength, int operationLimit) {
        if (maxRunLength == 1) {
            // Count mismatches against the pattern 0101... ; the other pattern needs the complement
            int mismatchCount = 0;
            for (int position = 0; position < textLength; position++) {
                int expectedBit = position & 1;
                if (binaryText.charAt(position) - '0' != expectedBit) {
                    mismatchCount++;
                }
            }
            return Math.min(mismatchCount, textLength - mismatchCount) <= operationLimit;
        }

        // Each run of length L needs L / (maxRunLength + 1) flips
        int flipsNeeded = 0;
        int runStart = 0;
        while (runStart < textLength) {
            int runEnd = runStart;
            while (runEnd < textLength && binaryText.charAt(runEnd) == binaryText.charAt(runStart)) {
                runEnd++;
            }
            flipsNeeded += (runEnd - runStart) / (maxRunLength + 1);
            if (flipsNeeded > operationLimit) {
                return false;
            }
            runStart = runEnd;
        }
        return flipsNeeded <= operationLimit;
    }
}
