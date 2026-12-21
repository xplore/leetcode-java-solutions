package io.github.xplore.leetcode.p1147;

import java.util.*;
import java.math.*;

// Approach: greedy: peel off the shortest equal prefix/suffix pair each time (rolling hash, verified with regionMatches); each pair adds 2 chunks, the leftover middle adds 1.
// Time: O(n) typical, Space: O(n).
public class Solution {
    public int longestDecomposition(String text) {
        char[] chars = text.toCharArray();
        int charsLength = chars.length;
        final long mod = 1000000007L, base = 131L;
        // left/right bound the part of the string not yet decomposed.
        int left = 0, right = charsLength - 1, ans = 0;
        while (left <= right) {
            long pre = 0, suf = 0, power = 1;
            boolean found = false;
            // Grow the prefix and suffix one character at a time, hashing both.
            for (int thirdIndex = 1; left + thirdIndex - 1 < right - thirdIndex + 1; thirdIndex++) {
                pre = (pre * base + chars[left + thirdIndex - 1]) % mod;
                suf = (suf + chars[right - thirdIndex + 1] * power) % mod;
                power = power * base % mod;
                // Equal hashes confirmed by a direct comparison: cut both chunks off.
                if (pre == suf && text.regionMatches(left, text, right - thirdIndex + 1, thirdIndex)) {
                    ans += 2;
                    left += thirdIndex;
                    right -= thirdIndex;
                    found = true;
                    break;
                }
            }
            // No pair found: the remaining middle is one chunk.
            if (!found) {
                ans++;
                break;
            }
        }
        return ans;
    }
}
