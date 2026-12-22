package io.github.xplore.leetcode.p1397;

import java.util.*;
import java.math.*;

// Approach: Build a KMP automaton for the evil string, then run a digit-style DP over positions.
// Track the matched prefix length of evil and whether the prefix still equals the lower or upper bound.
// Time: O(length * evilLength * 26), Space: O(evilLength)
public class Solution {
    public int findGoodStrings(int n, String s1, String s2, String evil) {
        final int modulo = 1_000_000_007;
        int length = n;
        int evilLength = evil.length();

        // Build the KMP failure table for evil
        int[] failure = new int[evilLength];
        for (int position = 1, matched = 0; position < evilLength; position++) {
            while (matched > 0 && evil.charAt(position) != evil.charAt(matched)) {
                matched = failure[matched - 1];
            }
            if (evil.charAt(position) == evil.charAt(matched)) {
                matched++;
            }
            failure[position] = matched;
        }

        // Automaton: next matched length when reading a letter in a given state
        int[][] automaton = new int[evilLength][26];
        for (int state = 0; state < evilLength; state++) {
            for (int letter = 0; letter < 26; letter++) {
                char letterChar = (char) ('a' + letter);
                if (evil.charAt(state) == letterChar) {
                    automaton[state][letter] = state + 1;
                } else if (state == 0) {
                    automaton[state][letter] = 0;
                } else {
                    automaton[state][letter] = automaton[failure[state - 1]][letter];
                }
            }
        }

        // ways[state][flags]: flags bit 1 = still equal to s1, bit 0 = still equal to s2
        int[][] ways = new int[evilLength][4];
        ways[0][3] = 1;
        for (int position = 0; position < length; position++) {
            int[][] nextWays = new int[evilLength][4];
            int lowChar = s1.charAt(position) - 'a';
            int highChar = s2.charAt(position) - 'a';
            for (int state = 0; state < evilLength; state++) {
                for (int flags = 0; flags < 4; flags++) {
                    int current = ways[state][flags];
                    if (current == 0) {
                        continue;
                    }
                    boolean tightLow = (flags & 2) != 0;
                    boolean tightHigh = (flags & 1) != 0;
                    int firstLetter = tightLow ? lowChar : 0;
                    int lastLetter = tightHigh ? highChar : 25;
                    for (int letter = firstLetter; letter <= lastLetter; letter++) {
                        int nextState = automaton[state][letter];
                        // Skip strings that contain evil
                        if (nextState == evilLength) {
                            continue;
                        }
                        int nextFlags = ((tightLow && letter == lowChar) ? 2 : 0)
                                | ((tightHigh && letter == highChar) ? 1 : 0);
                        nextWays[nextState][nextFlags] = (nextWays[nextState][nextFlags] + current) % modulo;
                    }
                }
            }
            ways = nextWays;
        }

        // Sum every surviving state
        long total = 0;
        for (int state = 0; state < evilLength; state++) {
            for (int flags = 0; flags < 4; flags++) {
                total += ways[state][flags];
            }
        }
        return (int) (total % modulo);
    }
}
