package io.github.xplore.leetcode.p1316;

import java.util.*;
import java.math.*;

// Approach: for each half-length, a run of positions where s[i] == s[i+len] of length >= len marks an echo substring; collect their double-hashes in a set to count distinct ones.
// Time: O(n^2), Space: O(n).
import java.util.*;

public class Solution {
    public int distinctEchoSubstrings(String text) {
        int textLength = text.length();
        final long firstModulus = 1_000_000_007L, secondModulus = 998_244_353L, second = 131;
        // Prefix hashes and powers under two moduli.
        long[] firstHashes = new long[textLength + 1], secondHashes = new long[textLength + 1], firstPowers = new long[textLength + 1], secondPowers = new long[textLength + 1];
        firstPowers[0] = secondPowers[0] = 1;
        for (int textIndex = 0; textIndex < textLength; textIndex++) {
            int count = text.charAt(textIndex) - 'a' + 1;
            firstHashes[textIndex + 1] = (firstHashes[textIndex] * second + count) % firstModulus;
            secondHashes[textIndex + 1] = (secondHashes[textIndex] * second + count) % secondModulus;
            firstPowers[textIndex + 1] = firstPowers[textIndex] * second % firstModulus;
            secondPowers[textIndex + 1] = secondPowers[textIndex] * second % secondModulus;
        }
        int ans = 0;
        HashSet<Long> seen = new HashSet<>();
        // Try every half-length.
        for (int len = 1; len * 2 <= textLength; len++) {
            seen.clear();
            int run = 0;
            for (int index = 0; index + len < textLength; index++) {
                // run = length of the current streak where text[i] == text[i+len].
                if (text.charAt(index) == text.charAt(index + len)) run++;
                else run = 0;
                // A streak of len means text[start..start+len) equals the next len characters.
                if (run >= len) {
                    int start = index - len + 1;
                    int end = start + len;
                    // Hash of the half (combined from two moduli) identifies it.
                    long first = ((firstHashes[end] - firstHashes[start] * firstPowers[len]) % firstModulus + firstModulus) % firstModulus;
                    long otherSecond = ((secondHashes[end] - secondHashes[start] * secondPowers[len]) % secondModulus + secondModulus) % secondModulus;
                    seen.add(first * secondModulus + otherSecond);
                }
            }
            ans += seen.size();
        }
        return ans;
    }
}
