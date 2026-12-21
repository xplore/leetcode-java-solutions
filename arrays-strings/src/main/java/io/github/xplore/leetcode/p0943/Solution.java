package io.github.xplore.leetcode.p0943;

import java.util.*;
import java.math.*;

// Approach: compute the overlap between every ordered pair of words, then bitmask DP (travelling-salesman style) maximising total overlap;
// rebuild the order from parent pointers and merge the words.
// Time: O(2^n * n^2), Space: O(2^n * n).
public class Solution {
    public String shortestSuperstring(String[] words) {
        int wordsLength = words.length;
        // overlap[i][j] = longest suffix of word i equal to a prefix of word j.
        int[][] overlap = new int[wordsLength][wordsLength];
        for (int wordsIndex = 0; wordsIndex < wordsLength; wordsIndex++) {
            for (int innerIndex = 0; innerIndex < wordsLength; innerIndex++) {
                if (wordsIndex == innerIndex) continue;
                String text = words[wordsIndex], otherText = words[innerIndex];
                int middle = Math.min(text.length(), otherText.length());
                for (int thirdIndex = middle - 1; thirdIndex > 0; thirdIndex--) {
                    if (text.regionMatches(text.length() - thirdIndex, otherText, 0, thirdIndex)) {
                        overlap[wordsIndex][innerIndex] = thirdIndex;
                        break;
                    }
                }
            }
        }
        int full = 1 << wordsLength;
        // memo[mask][last] = max overlap using the words in mask, ending with 'last'.
        int[][] memo = new int[full][wordsLength];
        int[][] par = new int[full][wordsLength];
        for (int mask = 1; mask < full; mask++) {
            for (int wordsIndex = 0; wordsIndex < wordsLength; wordsIndex++) {
                if ((mask & (1 << wordsIndex)) == 0) continue;
                int prev = mask ^ (1 << wordsIndex);
                if (prev == 0) {
                    memo[mask][wordsIndex] = 0;
                    par[mask][wordsIndex] = -1;
                    continue;
                }
                int best = -1, bestIndex = -1;
                for (int index = 0; index < wordsLength; index++) {
                    if ((prev & (1 << index)) == 0) continue;
                    int toNode = memo[prev][index] + overlap[index][wordsIndex];
                    if (toNode > best) {
                        best = toNode;
                        bestIndex = index;
                    }
                }
                memo[mask][wordsIndex] = best;
                par[mask][wordsIndex] = bestIndex;
            }
        }
        // Best final word, then follow the parent pointers backwards.
        int mask = full - 1, last = 0;
        for (int wordsIndex = 1; wordsIndex < wordsLength; wordsIndex++) if (memo[mask][wordsIndex] > memo[mask][last]) last = wordsIndex;
        int[] order = new int[wordsLength];
        int idx = wordsLength - 1;
        while (last != -1) {
            order[idx--] = last;
            int position = par[mask][last];
            mask ^= (1 << last);
            last = position;
        }
        // Merge: append only the non-overlapping part of each next word.
        StringBuilder builder = new StringBuilder(words[order[0]]);
        for (int wordsIndex = 1; wordsIndex < wordsLength; wordsIndex++) {
            builder.append(words[order[wordsIndex]], overlap[order[wordsIndex - 1]][order[wordsIndex]], words[order[wordsIndex]].length());
        }
        return builder.toString();
    }
}
