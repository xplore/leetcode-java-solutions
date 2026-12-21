package io.github.xplore.leetcode.p0126;

import java.util.*;
import java.math.*;

// Approach: BFS from beginWord to find shortest distances and record all parents on shortest paths,
// then DFS backwards from endWord through the parents to rebuild every shortest ladder.
// Time/Space: exponential in the worst case (output size).
import java.util.*;
public class Solution {
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        List<List<String>> result = new ArrayList<>();
        // Words still available to use.
        Set<String> dictionary = new HashSet<>(wordList);
        if (!dictionary.contains(endWord)) return result;
        dictionary.remove(beginWord);
        Map<String, Integer> distance = new HashMap<>();
        Map<String, List<String>> parents = new HashMap<>();
        Queue<String> queue = new ArrayDeque<>();
        queue.add(beginWord);
        distance.put(beginWord, 0);
        boolean found = false;
        // BFS level by level; stop after the level where endWord is first reached.
        while (!queue.isEmpty() && !found) {
            int size = queue.size();
            while (size-- > 0) {
                String word = queue.remove();
                int nextDistance = distance.get(word) + 1;
                char[] letters = word.toCharArray();
                // Try changing each letter to every other letter.
                for (int letterIndex = 0; letterIndex < letters.length; letterIndex++) {
                    char original = letters[letterIndex];
                    for (char replacement = 'a'; replacement <= 'z'; replacement++) {
                        if (replacement == original) continue;
                        letters[letterIndex] = replacement;
                        String next = new String(letters);
                        if (!dictionary.contains(next)) continue;
                        Integer previousDistance = distance.get(next);
                        // First time seen: record its distance and enqueue it.
                        if (previousDistance == null) {
                            distance.put(next, nextDistance);
                            queue.add(next);
                            previousDistance = nextDistance;
                        }
                        // Record every parent that gives a shortest path.
                        if (previousDistance == nextDistance) {
                            parents.computeIfAbsent(next, key -> new ArrayList<>()).add(word);
                            if (next.equals(endWord)) found = true;
                        }
                    }
                    letters[letterIndex] = original;
                }
            }
        }
        // Rebuild all shortest paths from endWord back to beginWord.
        if (found) build(endWord, beginWord, parents, new ArrayList<>(), result);
        return result;
    }
    private void build(String word, String begin, Map<String, List<String>> parents,
                       List<String> path, List<List<String>> result) {
        path.add(word);
        // Reached the start: store the path reversed.
        if (word.equals(begin)) {
            List<String> sequence = new ArrayList<>(path);
            Collections.reverse(sequence);
            result.add(sequence);
        } else {
            for (String parent : parents.get(word)) build(parent, begin, parents, path, result);
        }
        path.remove(path.size() - 1);
    }
}
