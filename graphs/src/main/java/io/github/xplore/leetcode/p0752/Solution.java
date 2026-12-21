package io.github.xplore.leetcode.p0752;

import java.util.*;
import java.math.*;

// Approach: BFS over the 10000 lock states; dead ends are marked as visited up front.
// Time: O(10^4 * 8), Space: O(10^4).
public class Solution {
    public int openLock(String[] deadends, String target) {
        boolean[] seen = new boolean[10000];
        for (String dead : deadends) seen[Integer.parseInt(dead)] = true;
        int goal = Integer.parseInt(target);
        // Impossible if start or target is a dead end.
        if (seen[0] || seen[goal]) return -1;
        int[] queue = new int[10000];
        int head = 0, tail = 1, steps = 0;
        seen[0] = true;
        while (head < tail) {
            int end = tail;
            while (head < end) {
                int state = queue[head++];
                if (state == goal) return steps;
                // Turn each wheel one step up and one step down.
                for (int place = 1; place <= 1000; place *= 10) {
                    int digit = state / place % 10;
                    int turnedUp = state + (digit == 9 ? -9 : 1) * place;
                    int down = state + (digit == 0 ? 9 : -1) * place;
                    if (!seen[turnedUp]) { seen[turnedUp] = true; queue[tail++] = turnedUp; }
                    if (!seen[down]) { seen[down] = true; queue[tail++] = down; }
                }
            }
            steps++;
        }
        return -1;
    }
}
