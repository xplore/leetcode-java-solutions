package io.github.xplore.leetcode.p0307;

import java.util.*;
import java.math.*;

// Approach: Fenwick tree (binary indexed tree) built in O(n), with a copy of the values to compute update differences.
// Time: O(log n) per update/query, Space: O(n).
public class NumArray {
    private final int[] tree;
    private final int[] values;
    public NumArray(int[] nums) {
        values = nums.clone();
        tree = new int[nums.length + 1];
        // Linear-time Fenwick construction: push each node's sum to its parent.
        for (int treeIndex = 1; treeIndex < tree.length; treeIndex++) {
            tree[treeIndex] += nums[treeIndex - 1];
            int parent = treeIndex + (treeIndex & -treeIndex);
            if (parent < tree.length) tree[parent] += tree[treeIndex];
        }
    }
    public void update(int index, int val) {
        // Add the change to every node that covers this index.
        int difference = val - values[index];
        values[index] = val;
        for (int treeIndex = index + 1; treeIndex < tree.length; treeIndex += treeIndex & -treeIndex) tree[treeIndex] += difference;
    }
    // Sum of range = prefix(right) - prefix(left - 1).
    public int sumRange(int left, int right) {
        return prefix(right + 1) - prefix(left);
    }
    private int prefix(int end) {
        int sum = 0;
        for (int index = end; index > 0; index -= index & -index) sum += tree[index];
        return sum;
    }
}
