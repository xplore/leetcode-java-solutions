package io.github.xplore.leetcode.p0187;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        List<String> result = new ArrayList<>();
        if (s.length() < 10) return result;
        BitSet seen = new BitSet(), reported = new BitSet();
        int code = 0;
        for (int i = 0; i < s.length(); i++) {
            int value = switch (s.charAt(i)) {
                case 'A' -> 0;
                case 'C' -> 1;
                case 'G' -> 2;
                default -> 3;
            };
            code = ((code << 2) | value) & ((1 << 20) - 1);
            if (i < 9) continue;
            if (seen.get(code) && !reported.get(code)) {
                result.add(s.substring(i - 9, i + 1));
                reported.set(code);
            }
            seen.set(code);
        }
        return result;
    }
}
