package io.github.xplore.leetcode.p1172;

import java.util.*;
import java.math.*;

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
        if (avail.isEmpty()) {
            int idx = data.size();
            data.add(new int[cap]);
            if (idx == sz.length) sz = Arrays.copyOf(sz, idx * 2);
            sz[idx] = 0;
            avail.add(idx);
        }
        int i = avail.first();
        data.get(i)[sz[i]++] = val;
        if (sz[i] == cap) avail.pollFirst();
    }

    public int pop() {
        int last = data.size() - 1;
        while (last >= 0 && sz[last] == 0) {
            data.remove(last);
            avail.remove(last);
            last--;
        }
        if (last < 0) return -1;
        return popFrom(last);
    }

    public int popAtStack(int index) {
        if (index >= data.size() || sz[index] == 0) return -1;
        return popFrom(index);
    }

    private int popFrom(int i) {
        int v = data.get(i)[--sz[i]];
        avail.add(i);
        return v;
    }
}
