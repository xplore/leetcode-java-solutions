package io.github.xplore.leetcode.p0354;

import java.util.*;
import java.math.*;

import java.util.Arrays;
public class Solution {
    public int maxEnvelopes(int[][] envelopes) {
        Arrays.sort(envelopes, (a, b) -> a[0] == b[0]
                ? Integer.compare(b[1], a[1]) : Integer.compare(a[0], b[0]));
        int[] tails = new int[envelopes.length];
        int length = 0;
        for (int[] envelope : envelopes) {
            int low = 0, high = length;
            while (low < high) {
                int middle = low + (high - low) / 2;
                if (tails[middle] < envelope[1]) low = middle + 1;
                else high = middle;
            }
            tails[low] = envelope[1];
            if (low == length) length++;
        }
        return length;
    }
}
