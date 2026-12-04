package io.github.xplore.leetcode.p0127;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> remaining = new HashSet<>(wordList);
        if (!remaining.contains(endWord)) return 0;
        Set<String> front = new HashSet<>(), back = new HashSet<>();
        front.add(beginWord);
        back.add(endWord);
        remaining.remove(beginWord);
        remaining.remove(endWord);
        int length = 1;
        while (!front.isEmpty() && !back.isEmpty()) {
            if (front.size() > back.size()) {
                Set<String> swap = front;
                front = back;
                back = swap;
            }
            Set<String> next = new HashSet<>();
            for (String word : front) {
                char[] letters = word.toCharArray();
                for (int i = 0; i < letters.length; i++) {
                    char original = letters[i];
                    for (char replacement = 'a'; replacement <= 'z'; replacement++) {
                        if (replacement == original) continue;
                        letters[i] = replacement;
                        String candidate = new String(letters);
                        if (back.contains(candidate)) return length + 1;
                        if (remaining.remove(candidate)) next.add(candidate);
                    }
                    letters[i] = original;
                }
            }
            front = next;
            length++;
        }
        return 0;
    }
}
