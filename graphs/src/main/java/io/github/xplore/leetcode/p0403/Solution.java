package io.github.xplore.leetcode.p0403;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public boolean canCross(int[] stones) {
        Map<Integer, Integer> indexByPosition = new HashMap<>();
        for (int i = 0; i < stones.length; i++) {
            if (i > 0 && stones[i] - stones[i - 1] > i) return false;
            indexByPosition.put(stones[i], i);
        }
        BitSet[] reachable = new BitSet[stones.length];
        for (int i = 0; i < stones.length; i++) reachable[i] = new BitSet();
        reachable[0].set(0);
        for (int i = 0; i < stones.length; i++) {
            for (int previous = reachable[i].nextSetBit(0); previous >= 0;
                 previous = reachable[i].nextSetBit(previous + 1)) {
                for (int jump = Math.max(1, previous - 1); jump <= previous + 1; jump++) {
                    long position = (long) stones[i] + jump;
                    if (position > Integer.MAX_VALUE) continue;
                    Integer next = indexByPosition.get((int) position);
                    if (next == null) continue;
                    if (next == stones.length - 1) return true;
                    reachable[next].set(jump);
                }
            }
        }
        return stones.length == 1;
    }
}
