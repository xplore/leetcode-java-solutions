package io.github.xplore.leetcode.p0030;

import java.util.*;
import java.math.*;

// Approach: sliding window over word-sized steps.
// Since all words have the same width, we run one window per starting offset (0..width-1) and move it a word at a time,
// counting words with a hash map and shrinking from the left when a word appears too often.
// Time: O(n * width) roughly, Space: O(words).
import java.util.*;
public class Solution {
    public List<Integer> findSubstring(String text, String[] words) {
        List<Integer> result = new ArrayList<>();
        // All words share the same width.
        int width = words[0].length();
        int total = width * words.length;
        if (total > text.length()) return result;
        // How many times each word must appear.
        Map<String, Integer> required = new HashMap<>();
        for (String word : words) required.merge(word, 1, Integer::sum);
        // One sliding pass for every alignment of the window.
        for (int offset = 0; offset < width; offset++) {
            Map<String, Integer> seen = new HashMap<>();
            int left = offset;
            int count = 0;
            // Move the right edge one word at a time.
            for (int right = offset; right + width <= text.length(); right += width) {
                String word = text.substring(right, right + width);
                Integer limit = required.get(word);
                // Unknown word: restart the window after it.
                if (limit == null) {
                    seen.clear();
                    count = 0;
                    left = right + width;
                    continue;
                }
                seen.merge(word, 1, Integer::sum);
                count++;
                // Too many copies of this word: shrink from the left until valid.
                while (seen.get(word) > limit) {
                    String removed = text.substring(left, left + width);
                    seen.put(removed, seen.get(removed) - 1);
                    left += width;
                    count--;
                }
                // Window holds exactly all words: record its start index.
                if (count == words.length) result.add(left);
            }
        }
        return result;
    }
}
