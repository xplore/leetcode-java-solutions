package io.github.xplore.leetcode.p0155;

import java.util.*;
import java.math.*;

import java.util.Arrays;
public class MinStack {
    private long[] differences = new long[16];
    private int size;
    private long minimum;
    public MinStack() {}
    public void push(int val) {
        if (size == differences.length) differences = Arrays.copyOf(differences, size * 2);
        if (size == 0) minimum = val;
        differences[size++] = (long) val - minimum;
        if (val < minimum) minimum = val;
    }
    public void pop() {
        long difference = differences[--size];
        if (difference < 0) minimum -= difference;
    }
    public int top() {
        long difference = differences[size - 1];
        return (int) (difference < 0 ? minimum : minimum + difference);
    }
    public int getMin() {
        return (int) minimum;
    }
}
