package io.github.xplore.leetcode.p1255;

import java.util.*;
import java.math.*;

// Approach: backtracking over words: for each word (in index order) either skip it or take it if the remaining letter supply covers it, tracking the best score.
// Time: O(2^n * 26), Space: O(n).
public class Solution {
    private int[][] cnt;
    private int[] val;
    // avail[c] = how many copies of letter c are still unused.
    private int[] avail = new int[26];
    private int best;

    public int maxScoreWords(String[] words, char[] letters, int[] score) {
        int wordsLength = words.length;
        cnt = new int[wordsLength][26];
        val = new int[wordsLength];
        for (char letter : letters) {
            avail[letter - 'a']++;
        }
        // Precompute each word's letter counts and its total score.
        for (int wordsIndex = 0; wordsIndex < wordsLength; wordsIndex++) {
            for (int columnIndex = 0; columnIndex < words[wordsIndex].length(); columnIndex++) {
                int count = words[wordsIndex].charAt(columnIndex) - 'a';
                cnt[wordsIndex][count]++;
                val[wordsIndex] += score[count];
            }
        }
        dfs(0, 0);
        return best;
    }

    private void dfs(int index, int cur) {
        // Every partial selection is a candidate answer.
        if (cur > best) {
            best = cur;
        }
        if (index == val.length) {
            return;
        }
        for (int valIndex = index; valIndex < val.length; valIndex++) {
            // Check whether the word can still be formed from the remaining letters.
            boolean isValid = true;
            for (int columnIndex = 0; columnIndex < 26; columnIndex++) {
                if (cnt[valIndex][columnIndex] > avail[columnIndex]) {
                    isValid = false;
                    break;
                }
            }
            if (!isValid) {
                continue;
            }
            // Take the word: use its letters, recurse, then give them back.
            for (int columnIndex = 0; columnIndex < 26; columnIndex++) {
                avail[columnIndex] -= cnt[valIndex][columnIndex];
            }
            dfs(valIndex + 1, cur + val[valIndex]);
            for (int columnIndex = 0; columnIndex < 26; columnIndex++) {
                avail[columnIndex] += cnt[valIndex][columnIndex];
            }
        }
    }
}
