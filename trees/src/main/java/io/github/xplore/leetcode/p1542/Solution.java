package io.github.xplore.leetcode.p1542;

import java.util.*;
import java.math.*;

// Approach: A substring can be rearranged into a palindrome when at most one digit has an odd count, i.e. its parity mask has at most one set bit.
// Track the parity mask of the prefix and the earliest index where each mask appeared; compare each prefix with masks equal to it or differing by one bit.
// Time: O(10 * n), Space: O(1024)
import java.util.*;

public class Solution {
    public int longestAwesome(String s) {
        int textLength = s.length();
        int maskCount = 1 << 10;
        // earliestIndex[mask] is the first prefix length having that parity mask; -1 means not seen yet
        int[] earliestIndex = new int[maskCount];
        Arrays.fill(earliestIndex, -1);
        // The empty prefix has mask 0 at length 0
        earliestIndex[0] = 0;

        int currentMask = 0;
        int longestLength = 0;
        for (int position = 0; position < textLength; position++) {
            // Toggle the parity bit of the current digit
            currentMask ^= 1 << (s.charAt(position) - '0');
            int prefixLength = position + 1;

            // Same mask earlier means every digit count in between is even
            if (earliestIndex[currentMask] != -1) {
                longestLength = Math.max(longestLength, prefixLength - earliestIndex[currentMask]);
            } else {
                earliestIndex[currentMask] = prefixLength;
            }

            // Masks differing by one bit mean exactly one digit has an odd count in between
            for (int digit = 0; digit < 10; digit++) {
                int neighbourMask = currentMask ^ (1 << digit);
                if (earliestIndex[neighbourMask] != -1) {
                    longestLength = Math.max(longestLength, prefixLength - earliestIndex[neighbourMask]);
                }
            }
        }
        return longestLength;
    }
}
