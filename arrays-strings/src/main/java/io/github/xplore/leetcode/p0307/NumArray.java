package io.github.xplore.leetcode.p0307;

import java.util.*;
import java.math.*;

public class NumArray {
    private final int[] tree;
    private final int[] values;
    public NumArray(int[] nums) {
        values = nums.clone();
        tree = new int[nums.length + 1];
        for (int i = 1; i < tree.length; i++) {
            tree[i] += nums[i - 1];
            int parent = i + (i & -i);
            if (parent < tree.length) tree[parent] += tree[i];
        }
    }
    public void update(int index, int val) {
        int difference = val - values[index];
        values[index] = val;
        for (int i = index + 1; i < tree.length; i += i & -i) tree[i] += difference;
    }
    public int sumRange(int left, int right) {
        return prefix(right + 1) - prefix(left);
    }
    private int prefix(int end) {
        int sum = 0;
        for (int i = end; i > 0; i -= i & -i) sum += tree[i];
        return sum;
    }
}
