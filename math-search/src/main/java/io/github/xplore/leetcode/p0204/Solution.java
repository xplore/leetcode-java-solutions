package io.github.xplore.leetcode.p0204;

import java.util.*;
import java.math.*;

import java.util.BitSet;
public class Solution {
    public int countPrimes(int n) {
        if (n <= 2) return 0;
        BitSet composite = new BitSet(n / 2);
        for (int prime = 3; (long) prime * prime < n; prime += 2) {
            if (composite.get(prime / 2)) continue;
            for (int multiple = prime * prime; multiple < n; multiple += 2 * prime) {
                composite.set(multiple / 2);
            }
        }
        int count = 1;
        for (int value = 3; value < n; value += 2) if (!composite.get(value / 2)) count++;
        return count;
    }
}
