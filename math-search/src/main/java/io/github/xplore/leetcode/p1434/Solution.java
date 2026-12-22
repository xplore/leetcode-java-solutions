package io.github.xplore.leetcode.p1434;

import java.util.*;
import java.math.*;

// Approach: Bitmask DP over people (at most 10). Process hats one by one; for each hat decide which liking person, if any, wears it.
// ways[mask] counts assignments where exactly the people in mask already have distinct hats.
// Time: O(40 * 2^n * n), Space: O(2^n + total preferences)
import java.util.*;

public class Solution {
    public int numberWays(List<List<Integer>> hats) {
        final int modulo = 1_000_000_007;
        int personCount = hats.size();
        int hatTypeCount = 40;

        // Count how many people like each hat, then fill the lists
        int[] peopleCountPerHat = new int[hatTypeCount + 1];
        for (List<Integer> preferredHats : hats) {
            for (int hat : preferredHats) {
                peopleCountPerHat[hat]++;
            }
        }
        int[][] peopleForHat = new int[hatTypeCount + 1][];
        for (int hat = 1; hat <= hatTypeCount; hat++) {
            peopleForHat[hat] = new int[peopleCountPerHat[hat]];
            peopleCountPerHat[hat] = 0;
        }
        for (int person = 0; person < personCount; person++) {
            for (int hat : hats.get(person)) {
                peopleForHat[hat][peopleCountPerHat[hat]++] = person;
            }
        }

        // ways[mask]: assignments where the people in mask are wearing distinct hats so far
        int fullMask = (1 << personCount) - 1;
        int[] ways = new int[fullMask + 1];
        ways[0] = 1;

        for (int hat = 1; hat <= hatTypeCount; hat++) {
            // Iterate masks downward so each hat is used at most once
            for (int mask = fullMask; mask >= 0; mask--) {
                for (int person : peopleForHat[hat]) {
                    if ((mask & (1 << person)) != 0) {
                        int previousMask = mask ^ (1 << person);
                        ways[mask] = (ways[mask] + ways[previousMask]) % modulo;
                    }
                }
            }
        }
        return ways[fullMask];
    }
}
