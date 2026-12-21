package io.github.xplore.leetcode.p0139;

import java.util.*;
import java.math.*;

// Approach: DP where possible[i] = prefix of length i can be segmented.
// Only substrings up to the longest dictionary word are tested.
// Time: O(n * L), Space: O(n).
import java.util.*;
public class Solution {
    public boolean wordBreak(String text, List<String> wordDict) {
        Set<String> words = new HashSet<>(wordDict);
        int longest = 0;
        for (String word : wordDict) longest = Math.max(longest, word.length());
        boolean[] possible = new boolean[text.length() + 1];
        // Empty prefix is always valid.
        possible[0] = true;
        for (int end = 1; end <= text.length(); end++) {
            for (int start = end - 1; start >= Math.max(0, end - longest); start--) {
                // Prefix ending at 'start' is valid and the next piece is a dictionary word.
                if (possible[start] && words.contains(text.substring(start, end))) {
                    possible[end] = true;
                    break;
                }
            }
        }
        return possible[text.length()];
    }
}
