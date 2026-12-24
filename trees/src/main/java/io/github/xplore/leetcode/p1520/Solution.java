package io.github.xplore.leetcode.p1520;

import java.util.*;
import java.math.*;

// Approach: Compute the first and last index of every letter. For each letter at its first occurrence, expand the interval
// to cover every letter inside it; the interval is valid only if no inner letter appears before the start.
// Valid intervals are either disjoint or nested, so a later nested interval replaces the previous overlapping one to stay shortest.
// Time: O(26 * n), Space: O(1) besides the output
import java.util.*;

public class Solution {
    public List<String> maxNumOfSubstrings(String s) {
        int textLength = s.length();

        // Record where each letter first and last appears
        int[] firstIndex = new int[26];
        int[] lastIndex = new int[26];
        Arrays.fill(firstIndex, -1);
        for (int position = 0; position < textLength; position++) {
            int letter = s.charAt(position) - 'a';
            if (firstIndex[letter] == -1) {
                firstIndex[letter] = position;
            }
            lastIndex[letter] = position;
        }

        List<int[]> chosenIntervals = new ArrayList<>();
        for (int position = 0; position < textLength; position++) {
            int letter = s.charAt(position) - 'a';
            // Only the first occurrence of a letter can start a valid interval
            if (position != firstIndex[letter]) {
                continue;
            }
            int intervalEnd = expandInterval(s, position, firstIndex, lastIndex);
            if (intervalEnd == -1) {
                continue;
            }
            if (!chosenIntervals.isEmpty() && position <= chosenIntervals.get(chosenIntervals.size() - 1)[1]) {
                // Overlaps the previous choice, so it is nested inside it and shorter; replace it
                chosenIntervals.set(chosenIntervals.size() - 1, new int[] {position, intervalEnd});
            } else {
                // Disjoint from everything chosen so far
                chosenIntervals.add(new int[] {position, intervalEnd});
            }
        }

        // Convert the chosen intervals to substrings
        List<String> answer = new ArrayList<>();
        for (int[] interval : chosenIntervals) {
            answer.add(s.substring(interval[0], interval[1] + 1));
        }
        return answer;
    }

    // Returns the end of the smallest closed interval starting at startIndex, or -1 if it would need an earlier start
    private int expandInterval(String s, int startIndex, int[] firstIndex, int[] lastIndex) {
        int intervalEnd = lastIndex[s.charAt(startIndex) - 'a'];
        for (int position = startIndex; position <= intervalEnd; position++) {
            int letter = s.charAt(position) - 'a';
            if (firstIndex[letter] < startIndex) {
                return -1;
            }
            intervalEnd = Math.max(intervalEnd, lastIndex[letter]);
        }
        return intervalEnd;
    }
}
