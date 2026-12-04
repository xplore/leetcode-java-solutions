package io.github.xplore.leetcode.p0233;

import java.util.*;
import java.math.*;

public class Solution {
    public int countDigitOne(int n) {
        long count = 0;
        for (long place = 1; place <= n; place *= 10) {
            long cycles = n / (place * 10);
            long remainder = n % (place * 10);
            count += cycles * place + Math.min(place, Math.max(0, remainder - place + 1));
        }
        return (int) count;
    }
}
