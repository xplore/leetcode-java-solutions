package io.github.xplore.leetcode.p0843;

import java.util.*;
import java.math.*;

// Approach: repeatedly guess the candidate word that minimises the worst-case number of candidates left (ties by sum of squares).
// After each guess keep only the words with the same number of matching positions.
// Time: O(n^2 * L) per guess, Space: O(n).
import java.util.*;

public class Solution {
    public void findSecretWord(String[] words, Master master) {
        List<String> cand = new ArrayList<>(Arrays.asList(words));
        List<String> all = Arrays.asList(words);
        while (!cand.isEmpty()) {
            String best = cand.get(0);
            int bestWorst = Integer.MAX_VALUE, bestSq = Integer.MAX_VALUE;
            // Evaluate each possible guess against all remaining candidates.
            for (String word : all) {
                int[] cnt = new int[7];
                // Count how many candidates would give each match score (0-6).
                for (String text : cand) cnt[match(word, text)]++;
                int worst = 0, squareSum = 0;
                for (int count : cnt) {
                    worst = Math.max(worst, count);
                    squareSum += count * count;
                }
                if (cnt[6] == 0) squareSum += 1;
                // Prefer the guess with the smallest worst group; break ties by the sum of squares.
                if (worst < bestWorst || (worst == bestWorst && squareSum < bestSq)) {
                    bestWorst = worst;
                    bestSq = squareSum;
                    best = word;
                }
            }
            int res = master.guess(best);
            if (res == best.length()) return;
            List<String> next = new ArrayList<>();
            // Keep only candidates consistent with the answer.
            for (String text : cand) if (match(best, text) == res) next.add(text);
            cand = next;
        }
    }

    private int match(String text, String otherText) {
        int count = 0;
        for (int charIndex = 0; charIndex < text.length(); charIndex++) if (text.charAt(charIndex) == otherText.charAt(charIndex)) count++;
        return count;
    }
}
