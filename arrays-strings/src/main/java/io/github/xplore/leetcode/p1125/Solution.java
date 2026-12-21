package io.github.xplore.leetcode.p1125;

import java.util.*;
import java.math.*;

// Approach: bitmask DP over skill sets. memo[mask] stores a bitmask of the smallest team (people indices) covering exactly those skills.
// Time: O(2^k * people), Space: O(2^k).
import java.util.*;

public class Solution {
    public int[] smallestSufficientTeam(String[] req_skills, List<List<String>> people) {
        int req_skillsLength = req_skills.length;
        // Map each required skill to a bit position.
        HashMap<String, Integer> idx = new HashMap<>();
        for (int req_skillsIndex = 0; req_skillsIndex < req_skillsLength; req_skillsIndex++) {
            idx.put(req_skills[req_skillsIndex], req_skillsIndex);
        }
        int peopleSize = people.size();
        int[] skillMasks = new int[peopleSize];
        // skillMasks[p] = set of required skills person p has.
        for (int peopleIndex = 0; peopleIndex < peopleSize; peopleIndex++) {
            for (String text : people.get(peopleIndex)) {
                Integer number = idx.get(text);
                if (number != null) {
                    skillMasks[peopleIndex] |= 1 << number;
                }
            }
        }
        // full = every required skill covered.
        int full = (1 << req_skillsLength) - 1;
        long[] memo = new long[full + 1];
        Arrays.fill(memo, -1L);
        memo[0] = 0;
        // For every reachable skill set, try adding each person.
        for (int mask = 0; mask < full; mask++) {
            if (memo[mask] < 0) {
                continue;
            }
            for (int peopleIndex = 0; peopleIndex < peopleSize; peopleIndex++) {
                int nextMask = mask | skillMasks[peopleIndex];
                if (nextMask == mask) {
                    continue;
                }
                long target = memo[mask] | (1L << peopleIndex);
                // Keep the team with fewer people.
                if (memo[nextMask] < 0 || Long.bitCount(target) < Long.bitCount(memo[nextMask])) {
                    memo[nextMask] = target;
                }
            }
        }
        // Convert the team bitmask into an index array.
        long best = memo[full];
        int[] res = new int[Long.bitCount(best)];
        int count = 0;
        for (int peopleIndex = 0; peopleIndex < peopleSize; peopleIndex++) {
            if ((best >> peopleIndex & 1L) != 0) {
                res[count++] = peopleIndex;
            }
        }
        return res;
    }
}
