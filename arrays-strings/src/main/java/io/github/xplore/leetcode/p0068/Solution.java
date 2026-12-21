package io.github.xplore.leetcode.p0068;

import java.util.*;
import java.math.*;

// Approach: greedy line packing.
// Take as many words as fit on a line, then spread the spare spaces evenly (extra spaces go to the leftmost gaps).
// The last line and single-word lines are left-aligned.
// Time: O(total characters), Space: O(1) extra.
import java.util.*;
public class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
        List<String> result = new ArrayList<>();
        int start = 0;
        while (start < words.length) {
            // Greedily extend the line while the words plus minimum one space between them fit.
            int end = start + 1;
            int letters = words[start].length();
            while (end < words.length && letters + words[end].length() + end - start <= maxWidth) {
                letters += words[end++].length();
            }
            // gaps = spaces slots between the chosen words.
            int gaps = end - start - 1;
            // Last line or a single word: left-justified with single spaces.
            boolean leftAligned = end == words.length || gaps == 0;
            // Otherwise every gap gets 'spaces', and the first 'extra' gaps get one more.
            int spaces = leftAligned ? 1 : (maxWidth - letters) / gaps;
            int extra = leftAligned ? 0 : (maxWidth - letters) % gaps;
            StringBuilder line = new StringBuilder(maxWidth);
            for (int index = start; index < end; index++) {
                line.append(words[index]);
                if (index + 1 < end) {
                    int padding = spaces + (index - start < extra ? 1 : 0);
                    for (int innerIndex = 0; innerIndex < padding; innerIndex++) line.append(' ');
                }
            }
            // Pad the end (needed for the last line and single-word lines).
            while (line.length() < maxWidth) line.append(' ');
            result.add(line.toString());
            start = end;
        }
        return result;
    }
}
