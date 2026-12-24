package io.github.xplore.leetcode.p1531;

import java.util.*;
import java.math.*;

// Approach: Dynamic programming over prefixes. bestLength[prefix][deletions] is the shortest encoding of the first prefix characters
// using at most that many deletions. Either delete the last character, or keep it as the end of a run, deleting the different
// characters between the run start and the end while counting the equal ones.
// Time: O(n^2 * k), Space: O(n * k)
public class Solution {
    public int getLengthOfOptimalCompression(String s, int k) {
        int textLength = s.length();
        int maxDeletions = k;
        int infinity = Integer.MAX_VALUE / 2;

        // bestLength[prefixLength][deletionsAllowed]; an empty prefix encodes to length 0
        int[][] bestLength = new int[textLength + 1][maxDeletions + 1];
        for (int prefixLength = 1; prefixLength <= textLength; prefixLength++) {
            for (int deletionsAllowed = 0; deletionsAllowed <= maxDeletions; deletionsAllowed++) {
                int currentBest = infinity;

                // Option 1: delete the last character of the prefix
                if (deletionsAllowed > 0) {
                    currentBest = bestLength[prefixLength - 1][deletionsAllowed - 1];
                }

                // Option 2: keep the last character and extend its run leftwards
                int sameCount = 0;
                int differentCount = 0;
                char lastCharacter = s.charAt(prefixLength - 1);
                for (int runStart = prefixLength; runStart >= 1; runStart--) {
                    if (s.charAt(runStart - 1) == lastCharacter) {
                        sameCount++;
                    } else {
                        // Characters different from the run must be deleted to keep the run together
                        differentCount++;
                        if (differentCount > deletionsAllowed) {
                            break;
                        }
                    }
                    int candidate = bestLength[runStart - 1][deletionsAllowed - differentCount] + encodedRunLength(sameCount);
                    currentBest = Math.min(currentBest, candidate);
                }
                bestLength[prefixLength][deletionsAllowed] = currentBest;
            }
        }
        return bestLength[textLength][maxDeletions];
    }

    // Length of a run after compression: the letter plus the digits of the count when the count is above 1
    private int encodedRunLength(int runCount) {
        if (runCount == 1) {
            return 1;
        }
        if (runCount < 10) {
            return 2;
        }
        if (runCount < 100) {
            return 3;
        }
        return 4;
    }
}
