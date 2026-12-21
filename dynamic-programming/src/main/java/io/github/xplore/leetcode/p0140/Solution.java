package io.github.xplore.leetcode.p0140;

import java.util.*;
import java.math.*;

// Approach: first DP from the right marking suffixes that can be broken (to prune dead ends),
// then backtracking to build all sentences.
// Time/Space: exponential in the worst case (output size).
import java.util.*;
public class Solution {
    public List<String> wordBreak(String text, List<String> wordDict) {
        Set<String> dictionary = new HashSet<>(wordDict);
        int longest = 0;
        for (String word : wordDict) longest = Math.max(longest, word.length());
        boolean[] possible = new boolean[text.length() + 1];
        // possible[i] = the suffix starting at i can be segmented.
        possible[text.length()] = true;
        for (int start = text.length() - 1; start >= 0; start--) {
            for (int end = start + 1; end <= Math.min(text.length(), start + longest); end++) {
                if (possible[end] && dictionary.contains(text.substring(start, end))) {
                    possible[start] = true;
                    break;
                }
            }
        }
        // Build the sentences only along possible suffixes.
        List<String> result = new ArrayList<>();
        build(text, 0, longest, dictionary, possible, new StringBuilder(), result);
        return result;
    }
    private void build(String text, int start, int longest, Set<String> dictionary,
                       boolean[] possible, StringBuilder sentence, List<String> result) {
        // Dead end: this suffix cannot be broken into words.
        if (!possible[start]) return;
        // Whole text consumed: record the sentence.
        if (start == text.length()) {
            result.add(sentence.toString());
            return;
        }
        int originalLength = sentence.length();
        for (int end = start + 1; end <= Math.min(text.length(), start + longest); end++) {
            if (!possible[end]) continue;
            String word = text.substring(start, end);
            if (!dictionary.contains(word)) continue;
            // Add a separating space, append the word, recurse, then undo.
            if (originalLength > 0) sentence.append(' ');
            sentence.append(word);
            build(text, end, longest, dictionary, possible, sentence, result);
            sentence.setLength(originalLength);
        }
    }
}
