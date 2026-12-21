package io.github.xplore.leetcode.p1220;

import java.util.*;
import java.math.*;

// Approach: DP over the last vowel. Each vowel may only be followed by specific vowels, so keep counts for strings ending in a, e, i, o, u and update for each added letter.
// Time: O(n), Space: O(1).
public class Solution {
    public int countVowelPermutation(int count) {
        final long MOD = 1_000_000_007L;
        // Counts of valid strings of length 1 ending in a, e, i, o, u.
        long first = 1, element = 1, index = 1, other = 1, fromNode = 1;
        for (int thirdIndex = 1; thirdIndex < count; thirdIndex++) {
            // 'a' may follow e, i, u.
            long nextA = (element + index + fromNode) % MOD;
            // 'e' may follow a, i.
            long nextE = (first + index) % MOD;
            // 'i' may follow e, o.
            long nextI = (element + other) % MOD;
            // 'o' may follow i.
            long nextO = index;
            // 'u' may follow i, o.
            long nextU = (index + other) % MOD;
            first = nextA; element = nextE; index = nextI; other = nextO; fromNode = nextU;
        }
        return (int) ((first + element + index + other + fromNode) % MOD);
    }
}
