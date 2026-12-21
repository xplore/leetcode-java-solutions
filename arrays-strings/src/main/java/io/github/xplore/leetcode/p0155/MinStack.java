package io.github.xplore.leetcode.p0155;

import java.util.*;
import java.math.*;

// Approach: store each value as its difference from the current minimum, so only one extra variable (the minimum) is needed.
// A negative difference means the pushed value was a new minimum; popping it restores the previous minimum.
// Time: O(1) per operation, Space: O(n).
import java.util.Arrays;
public class MinStack {
    private long[] differences = new long[16];
    private int size;
    private long minimum;
    public MinStack() {}
    public void push(int val) {
        // Grow the backing array when full.
        if (size == differences.length) differences = Arrays.copyOf(differences, size * 2);
        if (size == 0) minimum = val;
        // Store value - minimum (before updating the minimum).
        differences[size++] = (long) val - minimum;
        if (val < minimum) minimum = val;
    }
    public void pop() {
        long difference = differences[--size];
        // Popping a new minimum: restore the earlier minimum.
        if (difference < 0) minimum -= difference;
    }
    public int top() {
        long difference = differences[size - 1];
        // Negative difference: top equals the current minimum.
        return (int) (difference < 0 ? minimum : minimum + difference);
    }
    public int getMin() {
        return (int) minimum;
    }
}
