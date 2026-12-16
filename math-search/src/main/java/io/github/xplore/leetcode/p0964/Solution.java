package io.github.xplore.leetcode.p0964;

import java.util.*;
import java.math.*;

public class Solution {
    public int leastOpsExpressTarget(int x, int target) {
        long pos = 0, neg = 0;
        int k = 0;
        long t = target;
        while (t > 0) {
            int cur = (int) (t % x);
            t /= x;
            if (k == 0) {
                pos = cur * 2;
                neg = (x - cur) * 2;
            } else {
                long pos2 = Math.min(cur * k + pos, (cur + 1) * k + neg);
                long neg2 = Math.min((x - cur) * k + pos, (x - cur - 1) * k + neg);
                pos = pos2;
                neg = neg2;
            }
            k++;
        }
        return (int) (Math.min(pos, k + neg) - 1);
    }
}
