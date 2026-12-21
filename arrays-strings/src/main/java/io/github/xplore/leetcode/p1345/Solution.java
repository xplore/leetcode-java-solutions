package io.github.xplore.leetcode.p1345;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    public int minJumps(int[] arr) {
        int n = arr.length;
        if (n == 1) return 0;
        HashMap<Integer, List<Integer>> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            map.computeIfAbsent(arr[i], k -> new ArrayList<>()).add(i);
        }
        boolean[] seen = new boolean[n];
        int[] queue = new int[n];
        int head = 0, tail = 0;
        queue[tail++] = 0;
        seen[0] = true;
        int steps = 0;
        while (head < tail) {
            int size = tail - head;
            steps++;
            for (int s = 0; s < size; s++) {
                int i = queue[head++];
                List<Integer> same = map.get(arr[i]);
                if (same != null) {
                    for (int j : same) {
                        if (!seen[j]) {
                            if (j == n - 1) return steps;
                            seen[j] = true;
                            queue[tail++] = j;
                        }
                    }
                    map.remove(arr[i]);
                }
                if (i + 1 < n && !seen[i + 1]) {
                    if (i + 1 == n - 1) return steps;
                    seen[i + 1] = true;
                    queue[tail++] = i + 1;
                }
                if (i - 1 >= 0 && !seen[i - 1]) {
                    seen[i - 1] = true;
                    queue[tail++] = i - 1;
                }
            }
        }
        return steps;
    }
}
