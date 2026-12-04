package io.github.xplore.leetcode.p0030;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> result = new ArrayList<>();
        int width = words[0].length();
        int total = width * words.length;
        if (total > s.length()) return result;
        Map<String, Integer> required = new HashMap<>();
        for (String word : words) required.merge(word, 1, Integer::sum);
        for (int offset = 0; offset < width; offset++) {
            Map<String, Integer> seen = new HashMap<>();
            int left = offset;
            int count = 0;
            for (int right = offset; right + width <= s.length(); right += width) {
                String word = s.substring(right, right + width);
                Integer limit = required.get(word);
                if (limit == null) {
                    seen.clear();
                    count = 0;
                    left = right + width;
                    continue;
                }
                seen.merge(word, 1, Integer::sum);
                count++;
                while (seen.get(word) > limit) {
                    String removed = s.substring(left, left + width);
                    seen.put(removed, seen.get(removed) - 1);
                    left += width;
                    count--;
                }
                if (count == words.length) result.add(left);
            }
        }
        return result;
    }
}
