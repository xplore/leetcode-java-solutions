package io.github.xplore.leetcode.p3399;

import java.util.*;
import java.math.*;

// Approach: Binary search the answer (max run length). For length 1 compare against the two alternating patterns;
// for length >= 2 each run of length r needs r / (length + 1) flips to be split into pieces of at most length.
// Time: O(n log n), Space: O(1)
public class Solution {
    public int minLength(String s, int numOps) {
        String binaryText = s;
        int textLength = binaryText.length();

        // Check whether maximum run length 1 is reachable: text must become fully alternating
        int mismatchWithZeroStart = 0;
        for (int position = 0; position < textLength; position++) {
            int expectedDigit = position % 2;
            if (binaryText.charAt(position) - '0' != expectedDigit) {
                mismatchWithZeroStart++;
            }
        }
        int mismatchWithOneStart = textLength - mismatchWithZeroStart;
        if (Math.min(mismatchWithZeroStart, mismatchWithOneStart) <= numOps) {
            return 1;
        }

        // Binary search on the maximum allowed run length, starting from 2 up to the full length
        int lowLength = 2;
        int highLength = textLength;
        while (lowLength < highLength) {
            int middleLength = (lowLength + highLength) >>> 1;
            if (flipsNeeded(binaryText, middleLength) <= numOps) {
                // Feasible, try a smaller maximum run length
                highLength = middleLength;
            } else {
                lowLength = middleLength + 1;
            }
        }
        return lowLength;
    }

    // Counts flips needed so that every run has length at most allowedLength (allowedLength >= 2)
    private int flipsNeeded(String binaryText, int allowedLength) {
        int textLength = binaryText.length();
        int totalFlips = 0;
        int runStart = 0;
        while (runStart < textLength) {
            // Find the end of the current run of identical characters
            int runEnd = runStart;
            char runCharacter = binaryText.charAt(runStart);
            while (runEnd < textLength && binaryText.charAt(runEnd) == runCharacter) {
                runEnd++;
            }
            // One flip breaks up to allowedLength + 1 consecutive characters
            totalFlips += (runEnd - runStart) / (allowedLength + 1);
            runStart = runEnd;
        }
        return totalFlips;
    }
}
