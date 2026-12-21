package io.github.xplore.leetcode.p0440;

import java.util.*;
import java.math.*;

// Approach: walk the lexicographic tree. Count numbers under the current prefix; if k is beyond that, move to the next sibling, else go deeper.
// Time: O(log^2 n), Space: O(1).
public class Solution {
    public int findKthNumber(int upperBound, int rank) {
        int prefix = 1;
        rank--;
        while (rank > 0) {
            // Count numbers between prefix and prefix + 1 in lexicographic order.
            long first = prefix, next = prefix + 1L, count = 0;
            while (first <= upperBound) {
                count += Math.min(upperBound + 1L, next) - first;
                first *= 10;
                next *= 10;
            }
            // k-th number is not under this prefix: skip the whole subtree.
            if (count <= rank) {
                prefix++;
                rank -= (int) count;
            // It is under this prefix: step into the first child.
            } else {
                prefix *= 10;
                rank--;
            }
        }
        return prefix;
    }
}
