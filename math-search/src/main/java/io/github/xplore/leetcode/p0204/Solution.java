package io.github.xplore.leetcode.p0204;

import java.util.*;
import java.math.*;

// Approach: sieve of Eratosthenes over odd numbers only (bit i stands for 2i+1).
// Time: O(n log log n), Space: O(n).
import java.util.BitSet;
public class Solution {
    public int countPrimes(int limit) {
        // There are no primes below 2; start the count with 2 itself below.
        if (limit <= 2) return 0;
        BitSet composite = new BitSet(limit / 2);
        // Cross off odd multiples of each odd prime up to sqrt(n).
        for (int prime = 3; (long) prime * prime < limit; prime += 2) {
            if (composite.get(prime / 2)) continue;
            for (int multiple = prime * prime; multiple < limit; multiple += 2 * prime) {
                composite.set(multiple / 2);
            }
        }
        // 2 is prime; then count the uncrossed odd numbers.
        int primeCount = 1;
        for (int value = 3; value < limit; value += 2) if (!composite.get(value / 2)) primeCount++;
        return primeCount;
    }
}
