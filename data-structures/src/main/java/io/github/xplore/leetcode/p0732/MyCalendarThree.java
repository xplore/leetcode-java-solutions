package io.github.xplore.leetcode.p0732;

import java.util.*;
import java.math.*;

// Approach: dynamic segment tree with range add and global max (lazy 'covered' counts per node).
// Time: O(log C) per book, Space: O(n log C).
public class MyCalendarThree {
    private static final int CAPACITY = 1 << 16, LIMIT = 1_000_000_000;
    private final int[] left = new int[CAPACITY], right = new int[CAPACITY];
    private final int[] best = new int[CAPACITY], covered = new int[CAPACITY];
    private int size = 2; // node 0 is an empty sentinel, node 1 is the root

    public MyCalendarThree() {
    }

    public int book(int startTime, int endTime) {
        add(1, 0, LIMIT, startTime, endTime - 1);
        return best[1];
    }

    private void add(int node, int low, int high, int start, int end) {
        // Whole node covered: add one to its cover and best.
        if (start <= low && high <= end) {
            covered[node]++;
            best[node]++;
            return;
        }
        int mid = (low + high) >>> 1;
        if (start <= mid) {
            if (left[node] == 0) left[node] = size++;
            add(left[node], low, mid, start, end);
        }
        if (end > mid) {
            if (right[node] == 0) right[node] = size++;
            add(right[node], mid + 1, high, start, end);
        }
        // Best at a node = its own cover + the max of its children.
        best[node] = covered[node] + Math.max(best[left[node]], best[right[node]]);
    }
}
