package io.github.xplore.leetcode.p1354;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    public boolean isPossible(int[] target) {
        if (target.length == 1) return target[0] == 1;
        long sum = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int x : target) {
            sum += x;
            pq.add(x);
        }
        while (pq.peek() > 1) {
            int mx = pq.poll();
            long rest = sum - mx;
            if (rest == 1) return true;
            if (rest >= mx) return false;
            int nv = (int) (mx % rest);
            if (nv == 0) return false;
            sum = rest + nv;
            pq.add(nv);
        }
        return true;
    }
}
