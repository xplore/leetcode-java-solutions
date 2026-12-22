package io.github.xplore.leetcode.p1439;

import java.util.*;
import java.math.*;

// Approach: Merge rows one at a time, always keeping only the k smallest sums of the rows seen so far.
// Merging a sorted list of sums with a sorted row uses a min-heap, popping k times.
// Time: O(rowCount * k * log k), Space: O(k)
import java.util.*;

public class Solution {
    public int kthSmallest(int[][] mat, int k) {
        int rowCount = mat.length;
        int columnCount = mat[0].length;
        int keepCount = k;

        // Start with the first row as the sorted list of sums
        int[] sums = new int[columnCount];
        System.arraycopy(mat[0], 0, sums, 0, columnCount);
        int sumCount = Math.min(columnCount, keepCount);

        for (int rowIndex = 1; rowIndex < rowCount; rowIndex++) {
            int[] row = mat[rowIndex];
            // Heap entries: {sum, index in sums, index in row}
            PriorityQueue<int[]> heap = new PriorityQueue<>((first, second) -> Integer.compare(first[0], second[0]));
            for (int sumIndex = 0; sumIndex < sumCount; sumIndex++) {
                heap.add(new int[]{sums[sumIndex] + row[0], sumIndex, 0});
            }
            int nextCount = Math.min(keepCount, sumCount * columnCount);
            int[] nextSums = new int[nextCount];
            for (int resultIndex = 0; resultIndex < nextCount; resultIndex++) {
                int[] smallest = heap.poll();
                nextSums[resultIndex] = smallest[0];
                // Advance within the row for this base sum
                int nextColumn = smallest[2] + 1;
                if (nextColumn < columnCount) {
                    heap.add(new int[]{sums[smallest[1]] + row[nextColumn], smallest[1], nextColumn});
                }
            }
            sums = nextSums;
            sumCount = nextCount;
        }
        // The kth smallest overall sum
        return sums[keepCount - 1];
    }
}
