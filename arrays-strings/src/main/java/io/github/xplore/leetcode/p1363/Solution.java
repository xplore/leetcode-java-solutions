package io.github.xplore.leetcode.p1363;

import java.util.*;
import java.math.*;

public class Solution {
    public String largestMultipleOfThree(int[] digits) {
        int[] cnt = new int[10];
        int sum = 0;
        for (int d : digits) {
            cnt[d]++;
            sum += d;
        }
        int rem = sum % 3;
        if (rem != 0) {
            int[] same = rem == 1 ? new int[]{1, 4, 7} : new int[]{2, 5, 8};
            int[] other = rem == 1 ? new int[]{2, 5, 8} : new int[]{1, 4, 7};
            boolean done = false;
            for (int d : same) {
                if (cnt[d] > 0) {
                    cnt[d]--;
                    done = true;
                    break;
                }
            }
            if (!done) {
                int need = 2;
                for (int d : other) {
                    while (need > 0 && cnt[d] > 0) {
                        cnt[d]--;
                        need--;
                    }
                }
                if (need > 0) return "";
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int d = 9; d >= 0; d--) {
            for (int c = cnt[d]; c > 0; c--) sb.append((char) ('0' + d));
        }
        if (sb.length() == 0) return "";
        if (sb.charAt(0) == '0') return "0";
        return sb.toString();
    }
}
