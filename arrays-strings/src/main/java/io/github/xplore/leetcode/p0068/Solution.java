package io.github.xplore.leetcode.p0068;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
        List<String> result = new ArrayList<>();
        int start = 0;
        while (start < words.length) {
            int end = start + 1;
            int letters = words[start].length();
            while (end < words.length && letters + words[end].length() + end - start <= maxWidth) {
                letters += words[end++].length();
            }
            int gaps = end - start - 1;
            boolean leftAligned = end == words.length || gaps == 0;
            int spaces = leftAligned ? 1 : (maxWidth - letters) / gaps;
            int extra = leftAligned ? 0 : (maxWidth - letters) % gaps;
            StringBuilder line = new StringBuilder(maxWidth);
            for (int i = start; i < end; i++) {
                line.append(words[i]);
                if (i + 1 < end) {
                    int padding = spaces + (i - start < extra ? 1 : 0);
                    for (int j = 0; j < padding; j++) line.append(' ');
                }
            }
            while (line.length() < maxWidth) line.append(' ');
            result.add(line.toString());
            start = end;
        }
        return result;
    }
}
