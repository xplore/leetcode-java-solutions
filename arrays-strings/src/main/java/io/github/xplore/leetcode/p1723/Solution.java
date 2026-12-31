package io.github.xplore.leetcode.p1723;

import java.util.*;
import java.math.*;

// Approach: Bitmask DP over workers. bestForMask[mask] = minimal possible maximum load when the jobs in mask
// are split among the workers processed so far. Each new worker takes a submask of the remaining jobs.
// Time: O(k * 3^n), Space: O(2^n)
public class Solution {
    public int minimumTimeRequired(int[] jobs, int k) {
        int workerCount = k;
        int jobCount = jobs.length;
        int maskCount = 1 << jobCount;

        // Precompute the total duration of every subset of jobs.
        int[] subsetSum = new int[maskCount];
        for (int mask = 1; mask < maskCount; mask++) {
            int lowestBitIndex = Integer.numberOfTrailingZeros(mask);
            subsetSum[mask] = subsetSum[mask & (mask - 1)] + jobs[lowestBitIndex];
        }

        // With a single worker, the load is the whole subset sum.
        int[] bestForMask = subsetSum.clone();
        int[] nextBest = new int[maskCount];

        // Add one worker at a time.
        for (int workerIndex = 1; workerIndex < workerCount; workerIndex++) {
            nextBest[0] = 0;
            for (int mask = 1; mask < maskCount; mask++) {
                // Option: new worker takes nothing extra (keep previous best).
                int best = bestForMask[mask];
                // Enumerate non-empty submasks the new worker takes.
                for (int taken = mask; taken > 0; taken = (taken - 1) & mask) {
                    int candidate = Math.max(bestForMask[mask ^ taken], subsetSum[taken]);
                    if (candidate < best) {
                        best = candidate;
                    }
                }
                nextBest[mask] = best;
            }
            // Swap rolling arrays.
            int[] swapHolder = bestForMask;
            bestForMask = nextBest;
            nextBest = swapHolder;
        }

        // Answer is the best split of all jobs.
        return bestForMask[maskCount - 1];
    }
}
