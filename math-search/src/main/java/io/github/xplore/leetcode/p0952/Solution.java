package io.github.xplore.leetcode.p0952;

import java.util.*;
import java.math.*;

// Approach: union-find over numbers and their prime factors; two numbers sharing a factor end up in the same set.
// The answer is the largest set among the input numbers.
// Time: O(n sqrt(max)), Space: O(max).
public class Solution {
    private int[] parent;

    private int find(int node) {
        while (parent[node] != node) {
            parent[node] = parent[parent[node]];
            node = parent[node];
        }
        return node;
    }

    public int largestComponentSize(int[] nums) {
        int max = 0;
        for (int num : nums) if (num > max) max = num;
        parent = new int[max + 1];
        for (int index = 0; index <= max; index++) parent[index] = index;
        for (int num : nums) {
            int node = num;
            // Factor the number by trial division, uniting it with each prime factor.
            for (int position = 2; (long) position * position <= node; position++) {
                if (node % position == 0) {
                    int first = find(num), second = find(position);
                    if (first != second) parent[first] = second;
                    while (node % position == 0) node /= position;
                }
            }
            // Leftover prime factor greater than sqrt.
            if (node > 1) {
                int first = find(num), second = find(node);
                if (first != second) parent[first] = second;
            }
        }
        int[] count = new int[max + 1];
        int best = 0;
        // Count the numbers per component and take the largest.
        for (int num : nums) {
            int right = find(num);
            if (++count[right] > best) best = count[right];
        }
        return best;
    }
}
