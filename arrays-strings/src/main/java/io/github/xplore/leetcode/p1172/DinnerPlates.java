package io.github.xplore.leetcode.p1172;

import java.util.*;
import java.math.*;

// Approach: stacks stored in a list, plus a TreeSet of indices of stacks that still have room (lowest first). Pop trims empty stacks from the end.
// Time: O(log n) per operation, Space: O(total elements).
import java.util.*;

public class DinnerPlates {
    private final int cap;
    private final ArrayList<int[]> data = new ArrayList<>();
    private int[] sz = new int[16];
    private final TreeSet<Integer> avail = new TreeSet<>();

    public DinnerPlates(int capacity) {
        cap = capacity;
    }

    public void push(int val) {
        // No stack with space: create a new one.
        if (avail.isEmpty()) {
            int idx = data.size();
            data.add(new int[cap]);
            if (idx == sz.length) sz = Arrays.copyOf(sz, idx * 2);
            sz[idx] = 0;
            avail.add(idx);
        }
        // Push into the leftmost stack that is not full.
        int index = avail.first();
        data.get(index)[sz[index]++] = val;
        // Stack became full: no longer available.
        if (sz[index] == cap) avail.pollFirst();
    }

    public int pop() {
        // Drop empty stacks at the end.
        int last = data.size() - 1;
        while (last >= 0 && sz[last] == 0) {
            data.remove(last);
            avail.remove(last);
            last--;
        }
        if (last < 0) return -1;
        return popFrom(last);
    }

    // Pop from a specific stack.
    public int popAtStack(int index) {
        if (index >= data.size() || sz[index] == 0) return -1;
        return popFrom(index);
    }

    // The stack now has room again.
    private int popFrom(int index) {
        int toNode = data.get(index)[--sz[index]];
        avail.add(index);
        return toNode;
    }
}
