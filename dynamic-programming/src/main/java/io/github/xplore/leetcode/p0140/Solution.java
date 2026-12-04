package io.github.xplore.leetcode.p0140;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public List<String> wordBreak(String s, List<String> wordDict) {
        Set<String> dictionary = new HashSet<>(wordDict);
        int longest = 0;
        for (String word : wordDict) longest = Math.max(longest, word.length());
        boolean[] possible = new boolean[s.length() + 1];
        possible[s.length()] = true;
        for (int start = s.length() - 1; start >= 0; start--) {
            for (int end = start + 1; end <= Math.min(s.length(), start + longest); end++) {
                if (possible[end] && dictionary.contains(s.substring(start, end))) {
                    possible[start] = true;
                    break;
                }
            }
        }
        List<String> result = new ArrayList<>();
        build(s, 0, longest, dictionary, possible, new StringBuilder(), result);
        return result;
    }
    private void build(String s, int start, int longest, Set<String> dictionary,
                       boolean[] possible, StringBuilder sentence, List<String> result) {
        if (!possible[start]) return;
        if (start == s.length()) {
            result.add(sentence.toString());
            return;
        }
        int originalLength = sentence.length();
        for (int end = start + 1; end <= Math.min(s.length(), start + longest); end++) {
            if (!possible[end]) continue;
            String word = s.substring(start, end);
            if (!dictionary.contains(word)) continue;
            if (originalLength > 0) sentence.append(' ');
            sentence.append(word);
            build(s, end, longest, dictionary, possible, sentence, result);
            sentence.setLength(originalLength);
        }
    }
}
