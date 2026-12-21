package io.github.xplore.leetcode.p1044;

import java.util.*;
import java.math.*;

// Approach: binary search on the length of the duplicate substring; check each length with a double rolling hash (two moduli, random bases) and verify matches.
// Time: O(n log n), Space: O(n).
import java.util.*;

public class Solution {
    private char[] c;
    private long[] h1, h2, p1, p2;
    private static final long M1 = 1000000007L, M2 = 998244353L;

    public String longestDupSubstring(String text) {
        int textLength = text.length();
        c = text.toCharArray();
        Random rnd = new Random();
        // Two independent rolling hashes with random bases.
        long firstBase = 131 + rnd.nextInt(100000), secondBase = 137 + rnd.nextInt(100000);
        h1 = new long[textLength + 1];
        h2 = new long[textLength + 1];
        p1 = new long[textLength + 1];
        p2 = new long[textLength + 1];
        p1[0] = 1;
        p2[0] = 1;
        for (int textIndex = 0; textIndex < textLength; textIndex++) {
            h1[textIndex + 1] = (h1[textIndex] * firstBase + c[textIndex]) % M1;
            h2[textIndex + 1] = (h2[textIndex] * secondBase + c[textIndex]) % M2;
            p1[textIndex + 1] = p1[textIndex] * firstBase % M1;
            p2[textIndex + 1] = p2[textIndex] * secondBase % M2;
        }
        // Binary search the longest length that has a duplicate.
        int low = 1, high = textLength - 1, start = -1, len = 0;
        while (low <= high) {
            int mid = (low + high) >>> 1;
            int pos = find(mid, textLength, text);
            if (pos >= 0) {
                start = pos;
                len = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return start < 0 ? "" : text.substring(start, start + len);
    }

    // Hash every window of the given length; confirm a hash match with a direct comparison.
    private int find(int len, int textLength, String text) {
        HashMap<Long, Integer> seen = new HashMap<>(textLength * 2);
        for (int index = 0; index + len <= textLength; index++) {
            long first = ((h1[index + len] - h1[index] * p1[len]) % M1 + M1) % M1;
            long second = ((h2[index + len] - h2[index] * p2[len]) % M2 + M2) % M2;
            long key = first * M2 + second;
            Integer number = seen.get(key);
            if (number == null) {
                seen.put(key, index);
            } else if (text.regionMatches(number, text, index, len)) {
                return index;
            }
        }
        return -1;
    }
}
