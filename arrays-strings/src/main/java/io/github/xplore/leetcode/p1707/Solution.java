package io.github.xplore.leetcode.p1707;

import java.util.*;
import java.math.*;

// Approach: Offline queries sorted by limit; insert nums in increasing order into a binary trie,
// then greedily walk the trie choosing the opposite bit to maximise the XOR.
// Time: O((N + Q) * 30 + N log N + Q log Q), Space: O(N * 30)
import java.util.Arrays;

public class Solution {
    public int[] maximizeXor(int[] nums, int[][] queries) {
        int[] sortedNums = nums.clone();
        Arrays.sort(sortedNums);
        int queryCount = queries.length;

        // Order query indices by their limit using a packed long sort (limit high bits, index low bits).
        long[] packedQueries = new long[queryCount];
        for (int queryIndex = 0; queryIndex < queryCount; queryIndex++) {
            packedQueries[queryIndex] = ((long) queries[queryIndex][1] << 20) | queryIndex;
        }
        Arrays.sort(packedQueries);

        // Trie stored in flat arrays; node 0 is the root, 0 also means "no child".
        int bitCount = 30;
        int maxNodes = sortedNums.length * bitCount + 1;
        int[] zeroChild = new int[maxNodes];
        int[] oneChild = new int[maxNodes];
        int nodeCount = 1;

        int[] answers = new int[queryCount];
        int insertedCount = 0;

        for (int orderIndex = 0; orderIndex < queryCount; orderIndex++) {
            int queryIndex = (int) (packedQueries[orderIndex] & ((1 << 20) - 1));
            int queryValue = queries[queryIndex][0];
            int limit = queries[queryIndex][1];

            // Insert every number that is within the current limit.
            while (insertedCount < sortedNums.length && sortedNums[insertedCount] <= limit) {
                int number = sortedNums[insertedCount];
                int node = 0;
                for (int bitPosition = bitCount - 1; bitPosition >= 0; bitPosition--) {
                    if (((number >> bitPosition) & 1) == 0) {
                        if (zeroChild[node] == 0) {
                            zeroChild[node] = nodeCount++;
                        }
                        node = zeroChild[node];
                    } else {
                        if (oneChild[node] == 0) {
                            oneChild[node] = nodeCount++;
                        }
                        node = oneChild[node];
                    }
                }
                insertedCount++;
            }

            // No eligible number at all.
            if (insertedCount == 0) {
                answers[queryIndex] = -1;
                continue;
            }

            // Greedy walk: prefer the child whose bit differs from the query bit.
            int node = 0;
            int bestXor = 0;
            for (int bitPosition = bitCount - 1; bitPosition >= 0; bitPosition--) {
                int queryBit = (queryValue >> bitPosition) & 1;
                int preferredChild = queryBit == 0 ? oneChild[node] : zeroChild[node];
                if (preferredChild != 0) {
                    bestXor |= 1 << bitPosition;
                    node = preferredChild;
                } else {
                    node = queryBit == 0 ? zeroChild[node] : oneChild[node];
                }
            }
            answers[queryIndex] = bestXor;
        }
        return answers;
    }
}
