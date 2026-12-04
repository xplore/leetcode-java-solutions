package io.github.xplore.leetcode.p0752;

import java.util.*;
import java.math.*;

public class Solution {
    public int openLock(String[] deadends, String target) {
        boolean[] seen = new boolean[10000];
        for (String dead : deadends) seen[Integer.parseInt(dead)] = true;
        int goal = Integer.parseInt(target);
        if (seen[0] || seen[goal]) return -1;
        int[] queue = new int[10000];
        int head = 0, tail = 1, steps = 0;
        seen[0] = true;
        while (head < tail) {
            int end = tail;
            while (head < end) {
                int state = queue[head++];
                if (state == goal) return steps;
                for (int place = 1; place <= 1000; place *= 10) {
                    int digit = state / place % 10;
                    int up = state + (digit == 9 ? -9 : 1) * place;
                    int down = state + (digit == 0 ? 9 : -1) * place;
                    if (!seen[up]) { seen[up] = true; queue[tail++] = up; }
                    if (!seen[down]) { seen[down] = true; queue[tail++] = down; }
                }
            }
            steps++;
        }
        return -1;
    }
}
