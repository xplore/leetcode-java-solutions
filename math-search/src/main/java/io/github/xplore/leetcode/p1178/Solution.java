package io.github.xplore.leetcode.p1178;

import java.util.*;
import java.math.*;

// Approach: bitmask of letters per word, counted in a map. For each puzzle, enumerate subsets of its 6 non-first letters (plus the first letter) and add the count of words with that mask.
// Time: O(words + puzzles * 2^6), Space: O(words).
import java.util.*;

public class Solution {
    public List<Integer> findNumOfValidWords(String[] words, String[] puzzles) {
        HashMap<Integer, Integer> cnt = new HashMap<>();
        for (String word : words) {
            // Letter set of the word as a bitmask.
            int mask = 0;
            for (int charIndex = 0; charIndex < word.length(); charIndex++) {
                mask |= 1 << (word.charAt(charIndex) - 'a');
            }
            // Words with more than 7 distinct letters can never match a puzzle.
            if (Integer.bitCount(mask) <= 7) {
                cnt.merge(mask, 1, Integer::sum);
            }
        }
        List<Integer> res = new ArrayList<>(puzzles.length);
        for (String puzzle : puzzles) {
            // The first letter of a puzzle must appear in the word.
            int first = 1 << (puzzle.charAt(0) - 'a');
            int rest = 0;
            for (int charIndex = 1; charIndex < puzzle.length(); charIndex++) {
                rest |= 1 << (puzzle.charAt(charIndex) - 'a');
            }
            int total = 0;
            // Enumerate every subset of the remaining letters.
            int sub = rest;
            while (true) {
                Integer number = cnt.get(sub | first);
                if (number != null) {
                    total += number;
                }
                if (sub == 0) {
                    break;
                }
                // Next smaller subset.
                sub = (sub - 1) & rest;
            }
            res.add(total);
        }
        return res;
    }
}
