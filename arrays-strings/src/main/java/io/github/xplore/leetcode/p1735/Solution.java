package io.github.xplore.leetcode.p1735;

import java.util.*;
import java.math.*;

// Approach: Factorize each k with a smallest-prime-factor sieve; for a prime with exponent e,
// distributing e identical factors into n slots gives C(n+e-1, e). Multiply over all primes.
// Time: O(maxValue + queryCount * log(maxValue)), Space: O(maxValue)
public class Solution {
    private static final int MODULUS = 1_000_000_007;
    private static final int MAX_VALUE = 10_000;
    private static final int MAX_EXPONENT = 14;

    public int[] waysToFillArray(int[][] queries) {
        int queryCount = queries.length;

        // Find the largest array length to size the factorial tables
        int maxLength = 0;
        for (int queryIndex = 0; queryIndex < queryCount; queryIndex++) {
            maxLength = Math.max(maxLength, queries[queryIndex][0]);
        }
        int tableSize = maxLength + MAX_EXPONENT + 1;

        // Smallest prime factor sieve up to the maximum product value
        int[] smallestPrimeFactor = new int[MAX_VALUE + 1];
        for (int candidate = 2; candidate <= MAX_VALUE; candidate++) {
            if (smallestPrimeFactor[candidate] == 0) {
                for (int multiple = candidate; multiple <= MAX_VALUE; multiple += candidate) {
                    if (smallestPrimeFactor[multiple] == 0) {
                        smallestPrimeFactor[multiple] = candidate;
                    }
                }
            }
        }

        // Factorials and inverse factorials modulo the prime
        long[] factorial = new long[tableSize];
        long[] inverseFactorial = new long[tableSize];
        factorial[0] = 1;
        for (int position = 1; position < tableSize; position++) {
            factorial[position] = factorial[position - 1] * position % MODULUS;
        }
        inverseFactorial[tableSize - 1] = modularPower(factorial[tableSize - 1], MODULUS - 2);
        for (int position = tableSize - 1; position > 0; position--) {
            inverseFactorial[position - 1] = inverseFactorial[position] * position % MODULUS;
        }

        int[] answers = new int[queryCount];
        for (int queryIndex = 0; queryIndex < queryCount; queryIndex++) {
            int length = queries[queryIndex][0];
            int remaining = queries[queryIndex][1];
            long ways = 1;

            // Peel off each prime factor and multiply in its distribution count
            while (remaining > 1) {
                int prime = smallestPrimeFactor[remaining];
                int exponent = 0;
                while (remaining % prime == 0) {
                    remaining /= prime;
                    exponent++;
                }
                // C(length + exponent - 1, exponent)
                int top = length + exponent - 1;
                long combination = factorial[top] * inverseFactorial[exponent] % MODULUS
                        * inverseFactorial[top - exponent] % MODULUS;
                ways = ways * combination % MODULUS;
            }
            answers[queryIndex] = (int) ways;
        }
        return answers;
    }

    // Fast modular exponentiation
    private static long modularPower(long base, long exponent) {
        long result = 1;
        long current = base % MODULUS;
        while (exponent > 0) {
            if ((exponent & 1) == 1) {
                result = result * current % MODULUS;
            }
            current = current * current % MODULUS;
            exponent >>= 1;
        }
        return result;
    }
}
