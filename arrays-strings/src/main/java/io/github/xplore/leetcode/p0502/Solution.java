package io.github.xplore.leetcode.p0502;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        long[] projects = new long[profits.length];
        for (int i = 0; i < profits.length; i++) projects[i] = ((long) capital[i] << 32) | profits[i];
        Arrays.sort(projects);
        PriorityQueue<Integer> available = new PriorityQueue<>(Comparator.reverseOrder());
        int index = 0;
        while (k-- > 0) {
            while (index < projects.length && (projects[index] >>> 32) <= w) {
                available.add((int) projects[index++]);
            }
            if (available.isEmpty()) break;
            w += available.remove();
        }
        return w;
    }
}
