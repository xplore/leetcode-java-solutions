package io.github.xplore.leetcode.p0127;

import java.util.*;
import java.math.*;

// Approach: bidirectional BFS - always expand the smaller frontier; stop when the frontiers meet.
// Time: O(N * L * 26), Space: O(N).
import java.util.*;
public class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> remaining = new HashSet<>(wordList);
        if (!remaining.contains(endWord)) return 0;
        // 'front' and 'back' are the two search frontiers.
        Set<String> front = new HashSet<>(), back = new HashSet<>();
        front.add(beginWord);
        back.add(endWord);
        remaining.remove(beginWord);
        remaining.remove(endWord);
        int length = 1;
        while (!front.isEmpty() && !back.isEmpty()) {
            // Expand the smaller frontier to keep the search small.
            if (front.size() > back.size()) {
                Set<String> swap = front;
                front = back;
                back = swap;
            }
            Set<String> next = new HashSet<>();
            for (String word : front) {
                char[] letters = word.toCharArray();
                for (int letterIndex = 0; letterIndex < letters.length; letterIndex++) {
                    char original = letters[letterIndex];
                    for (char replacement = 'a'; replacement <= 'z'; replacement++) {
                        if (replacement == original) continue;
                        letters[letterIndex] = replacement;
                        String candidate = new String(letters);
                        // The other frontier contains this word: the ladders meet.
                        if (back.contains(candidate)) return length + 1;
                        // Unvisited dictionary word: remove it (mark visited) and add to the next frontier.
                        if (remaining.remove(candidate)) next.add(candidate);
                    }
                    letters[letterIndex] = original;
                }
            }
            front = next;
            length++;
        }
        return 0;
    }
}
