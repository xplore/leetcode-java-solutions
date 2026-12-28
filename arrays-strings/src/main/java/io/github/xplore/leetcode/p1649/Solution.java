package io.github.xplore.leetcode.p1649;

import java.util.*;
import java.math.*;

// Approach: Fenwick tree (binary indexed tree) over values counts how many inserted elements are <= a value.
// For each instruction, cost is min(strictly smaller count, strictly greater count); accumulate modulo 1e9+7.
// Time: O(N log V), Space: O(V)
public class Solution {
    public int createSortedArray(int[] instructions) {
        final int modulus = 1_000_000_007;

        // find the largest value so the tree is only as big as needed
        int maxValue = 0;
        for (int value : instructions) {
            if (value > maxValue) {
                maxValue = value;
            }
        }

        // tree is 1-indexed; countTree stores prefix counts of inserted values
        int[] countTree = new int[maxValue + 1];
        long totalCost = 0;
        int insertedCount = 0;

        // process instructions in order, inserting each into the sorted array
        for (int value : instructions) {
            // count of inserted elements strictly smaller than value
            int smallerCount = 0;
            for (int position = value - 1; position > 0; position -= position & -position) {
                smallerCount += countTree[position];
            }
            // count of inserted elements <= value
            int notGreaterCount = 0;
            for (int position = value; position > 0; position -= position & -position) {
                notGreaterCount += countTree[position];
            }
            int greaterCount = insertedCount - notGreaterCount;

            // cheaper side determines the insertion cost
            totalCost += Math.min(smallerCount, greaterCount);

            // record the new value in the tree
            for (int position = value; position <= maxValue; position += position & -position) {
                countTree[position]++;
            }
            insertedCount++;
        }

        // final result modulo 1e9+7
        return (int) (totalCost % modulus);
    }
}
