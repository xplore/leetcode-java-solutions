package io.github.xplore.leetcode.p0745;

import java.util.*;
import java.math.*;

// Approach: precompute every 'prefix#suffix' combination of each word in a hash map storing the largest index; queries are a single lookup.
// Time: O(L^3) per word to build, O(L) per query, Space: O(N * L^2).
public class WordFilter {
    private final java.util.HashMap<String, Integer> index;

    public WordFilter(String[] words) {
        java.util.HashMap<String, Integer> latest = new java.util.HashMap<>(words.length * 2);
        // The latest index wins for repeated words.
        for (int wordIndex = 0; wordIndex < words.length; wordIndex++) latest.put(words[wordIndex], wordIndex);
        index = new java.util.HashMap<>(latest.size() * 64);
        StringBuilder key = new StringBuilder(16);
        for (java.util.Map.Entry<String, Integer> entry : latest.entrySet()) {
            String word = entry.getKey();
            int length = word.length(), position = entry.getValue();
            // Every prefix paired with every suffix.
            for (int otherPosition = 1; otherPosition <= length; otherPosition++) {
                for (int query = 0; query < length; query++) {
                    key.setLength(0);
                    key.append(word, 0, otherPosition).append('#').append(word, query, length);
                    index.merge(key.toString(), position, Math::max);
                }
            }
        }
    }

    public int f(String pref, String suff) {
        return index.getOrDefault(pref + '#' + suff, -1);
    }
}
