package io.github.xplore.leetcode.p0126;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        List<List<String>> result = new ArrayList<>();
        Set<String> dictionary = new HashSet<>(wordList);
        if (!dictionary.contains(endWord)) return result;
        dictionary.remove(beginWord);
        Map<String, Integer> distance = new HashMap<>();
        Map<String, List<String>> parents = new HashMap<>();
        Queue<String> queue = new ArrayDeque<>();
        queue.add(beginWord);
        distance.put(beginWord, 0);
        boolean found = false;
        while (!queue.isEmpty() && !found) {
            int size = queue.size();
            while (size-- > 0) {
                String word = queue.remove();
                int nextDistance = distance.get(word) + 1;
                char[] letters = word.toCharArray();
                for (int i = 0; i < letters.length; i++) {
                    char original = letters[i];
                    for (char replacement = 'a'; replacement <= 'z'; replacement++) {
                        if (replacement == original) continue;
                        letters[i] = replacement;
                        String next = new String(letters);
                        if (!dictionary.contains(next)) continue;
                        Integer previousDistance = distance.get(next);
                        if (previousDistance == null) {
                            distance.put(next, nextDistance);
                            queue.add(next);
                            previousDistance = nextDistance;
                        }
                        if (previousDistance == nextDistance) {
                            parents.computeIfAbsent(next, key -> new ArrayList<>()).add(word);
                            if (next.equals(endWord)) found = true;
                        }
                    }
                    letters[i] = original;
                }
            }
        }
        if (found) build(endWord, beginWord, parents, new ArrayList<>(), result);
        return result;
    }
    private void build(String word, String begin, Map<String, List<String>> parents,
                       List<String> path, List<List<String>> result) {
        path.add(word);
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
