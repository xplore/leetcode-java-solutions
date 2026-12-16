package io.github.xplore.leetcode.p0975;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    public int oddEvenJumps(int[] arr) {
        int n = arr.length;
        long[] keys = new long[n];
        for (int i = 0; i < n; i++) keys[i] = ((long) arr[i] << 20) | i;
        Arrays.sort(keys);
        int[] odd = new int[n];
        int[] even = new int[n];
        Arrays.fill(odd, -1);
        Arrays.fill(even, -1);
        int[] stack = new int[n];
        int sp = 0;
        // odd jump: smallest value >= arr[i], smallest index
        for (int k = 0; k < n; k++) {
            int i = (int) (keys[k] & 0xFFFFF);
            while (sp > 0 && stack[sp - 1] < i) odd[stack[--sp]] = i;
            stack[sp++] = i;
        }
        for (int i = 0; i < n; i++) keys[i] = ((long) (100000 - arr[i]) << 20) | i;
        Arrays.sort(keys);
        sp = 0;
        // even jump: largest value <= arr[i], smallest index
        for (int k = 0; k < n; k++) {
            int i = (int) (keys[k] & 0xFFFFF);
            while (sp > 0 && stack[sp - 1] < i) even[stack[--sp]] = i;
            stack[sp++] = i;
        }
        boolean[] higher = new boolean[n];
        boolean[] lower = new boolean[n];
        higher[n - 1] = true;
        lower[n - 1] = true;
        int ans = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (odd[i] >= 0) higher[i] = lower[odd[i]];
            if (even[i] >= 0) lower[i] = higher[even[i]];
            if (higher[i]) ans++;
        }
        return ans;
    }
}
