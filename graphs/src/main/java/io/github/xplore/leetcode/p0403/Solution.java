package io.github.xplore.leetcode.p0403;

import java.util.*;
import java.math.*;

// Approach: DP over stones; reachable[i] is a bitset of jump sizes that can land on stone i.
// From each (stone, last jump) try jumps of k-1, k and k+1.
// Time: O(n^2), Space: O(n^2) bits.
import java.util.*;
public class Solution {
    public boolean canCross(int[] stones) {
        Map<Integer, Integer> indexByPosition = new HashMap<>();
        for (int stoneIndex = 0; stoneIndex < stones.length; stoneIndex++) {
            // Gaps larger than the stone index can never be crossed.
            if (stoneIndex > 0 && stones[stoneIndex] - stones[stoneIndex - 1] > stoneIndex) return false;
            indexByPosition.put(stones[stoneIndex], stoneIndex);
        }
        BitSet[] reachable = new BitSet[stones.length];
        for (int stoneIndex = 0; stoneIndex < stones.length; stoneIndex++) reachable[stoneIndex] = new BitSet();
        reachable[0].set(0);
        for (int stoneIndex = 0; stoneIndex < stones.length; stoneIndex++) {
            for (int previous = reachable[stoneIndex].nextSetBit(0); previous >= 0;
                 previous = reachable[stoneIndex].nextSetBit(previous + 1)) {
                // Try the next jump sizes (previous - 1, previous, previous + 1).
                for (int jump = Math.max(1, previous - 1); jump <= previous + 1; jump++) {
                    long position = (long) stones[stoneIndex] + jump;
                    if (position > Integer.MAX_VALUE) continue;
                    Integer next = indexByPosition.get((int) position);
                    if (next == null) continue;
                    // Reached the last stone.
                    if (next == stones.length - 1) return true;
                    reachable[next].set(jump);
                }
            }
        }
        return stones.length == 1;
    }
}
