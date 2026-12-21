package io.github.xplore.leetcode.p1032;

import java.util.*;
import java.math.*;

// Approach: a trie of reversed words, and a circular buffer of the most recent letters. Each query walks the trie from the newest letter backwards.
// Time: O(max word length) per query, Space: O(total characters).
public class StreamChecker {
    private final int[][] next;
    private final boolean[] end;
    private int nodes = 1;
    private final char[] buf;
    private int len = 0;
    private final int maxLen;

    public StreamChecker(String[] words) {
        int total = 1, middle = 0;
        for (String word : words) {
            total += word.length();
            if (word.length() > middle) middle = word.length();
        }
        maxLen = middle;
        buf = new char[middle];
        next = new int[total][26];
        end = new boolean[total];
        // Insert each word reversed.
        for (String word : words) {
            int cur = 0;
            for (int index = word.length() - 1; index >= 0; index--) {
                int letterIndex = word.charAt(index) - 'a';
                if (next[cur][letterIndex] == 0) {
                    next[cur][letterIndex] = nodes++;
                }
                cur = next[cur][letterIndex];
            }
            end[cur] = true;
        }
    }

    // Store the letter in the circular buffer and walk back through the most recent letters.
    public boolean query(char letter) {
        buf[len % maxLen] = letter;
        len++;
        int cur = 0;
        int limit = Math.min(len, maxLen);
        for (int thirdIndex = 0; thirdIndex < limit; thirdIndex++) {
            int letterIndex = buf[((len - 1 - thirdIndex) % maxLen + maxLen) % maxLen] - 'a';
            cur = next[cur][letterIndex];
            // No word path continues: no suffix matches.
            if (cur == 0) return false;
            // A word ends here: a suffix of the stream matches.
            if (end[cur]) return true;
        }
        return false;
    }
}
