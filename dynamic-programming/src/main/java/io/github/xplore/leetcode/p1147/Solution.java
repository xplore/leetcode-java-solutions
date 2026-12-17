package io.github.xplore.leetcode.p1147;

import java.util.*;
import java.math.*;

public class Solution {
    public int longestDecomposition(String text) {
        char[] c = text.toCharArray();
        int n = c.length;
        final long mod = 1000000007L, base = 131L;
        int l = 0, r = n - 1, ans = 0;
        while (l <= r) {
            long pre = 0, suf = 0, pw = 1;
            boolean found = false;
            for (int k = 1; l + k - 1 < r - k + 1; k++) {
                pre = (pre * base + c[l + k - 1]) % mod;
                suf = (suf + c[r - k + 1] * pw) % mod;
                pw = pw * base % mod;
                if (pre == suf && text.regionMatches(l, text, r - k + 1, k)) {
                    ans += 2;
                    l += k;
                    r -= k;
                    found = true;
                    break;
                }
            }
            if (!found) {
                ans++;
                break;
            }
        }
        return ans;
    }
}
