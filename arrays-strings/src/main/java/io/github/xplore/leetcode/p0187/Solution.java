package io.github.xplore.leetcode.p0187;

import java.util.*;
import java.math.*;

// Approach: rolling 2-bit encoding of the last 10 characters (20 bits); BitSets record seen and already reported sequences.
// Time: O(n), Space: O(2^20).
import java.util.*;
public class Solution {
    public List<String> findRepeatedDnaSequences(String text) {
        List<String> result = new ArrayList<>();
        if (text.length() < 10) return result;
        BitSet seen = new BitSet(), reported = new BitSet();
        int code = 0;
        for (int charIndex = 0; charIndex < text.length(); charIndex++) {
            // Encode A, C, G, T as 2 bits each.
            int value = switch (text.charAt(charIndex)) {
                case 'A' -> 0;
                case 'C' -> 1;
                case 'G' -> 2;
                default -> 3;
            };
            // Slide the window: shift in 2 new bits and keep the last 20 bits.
            code = ((code << 2) | value) & ((1 << 20) - 1);
            if (charIndex < 9) continue;
            // Second occurrence (and not yet reported): add the sequence.
            if (seen.get(code) && !reported.get(code)) {
                result.add(text.substring(charIndex - 9, charIndex + 1));
                reported.set(code);
            }
            seen.set(code);
        }
        return result;
    }
}
