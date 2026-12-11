package io.github.xplore.leetcode.p0745;

import java.util.*;
import java.math.*;

public class WordFilter {
    private final java.util.HashMap<String, Integer> index;

    public WordFilter(String[] words) {
        java.util.HashMap<String, Integer> latest = new java.util.HashMap<>(words.length * 2);
        for (int i = 0; i < words.length; i++) latest.put(words[i], i);
        index = new java.util.HashMap<>(latest.size() * 64);
        StringBuilder key = new StringBuilder(16);
        for (java.util.Map.Entry<String, Integer> entry : latest.entrySet()) {
            String word = entry.getKey();
            int length = word.length(), position = entry.getValue();
            for (int p = 1; p <= length; p++) {
                for (int q = 0; q < length; q++) {
                    key.setLength(0);
                    key.append(word, 0, p).append('#').append(word, q, length);
                    index.merge(key.toString(), position, Math::max);
                }
            }
        }
    }

    public int f(String pref, String suff) {
        return index.getOrDefault(pref + '#' + suff, -1);
    }
}
