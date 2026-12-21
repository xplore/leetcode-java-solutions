package io.github.xplore.leetcode.p1383;

import java.util.*;
import java.math.*;

// Approach: sort engineers by efficiency (descending) and sweep, keeping the k fastest speeds in a min-heap; performance = speed sum * current (minimum) efficiency.
// Time: O(n log n), Space: O(k).
import java.util.*;

public class Solution {
    public int maxPerformance(int count, int[] speed, int[] efficiency, int limit) {
        long[] firstValues = new long[count];
        // Pack efficiency and speed together for sorting.
        for (int index = 0; index < count; index++) firstValues[index] = ((long) efficiency[index] << 17) | speed[index];
        Arrays.sort(firstValues);
        int[] heap = new int[limit + 1];
        int size = 0;
        long sum = 0, best = 0;
        // Go from the highest efficiency to the lowest.
        for (int index = count - 1; index >= 0; index--) {
            int currentSpeed = (int) (firstValues[index] & 131071L);
            long eff = firstValues[index] >> 17;
            // Heap full: replace the slowest member only if this one is faster.
            if (size == limit) {
                if (heap[0] >= currentSpeed) {
                    continue;
                }
                sum -= heap[0];
                heap[0] = currentSpeed;
                // Sift down to restore the heap.
                int position = 0;
                while (true) {
                    int left = 2 * position + 1, right = left + 1, otherSum = position;
                    if (left < size && heap[left] < heap[otherSum]) otherSum = left;
                    if (right < size && heap[right] < heap[otherSum]) otherSum = right;
                    if (otherSum == position) break;
                    int target = heap[position]; heap[position] = heap[otherSum]; heap[otherSum] = target;
                    position = otherSum;
                }
            // Heap has room: add and sift up.
            } else {
                int column = size++;
                heap[column] = currentSpeed;
                while (column > 0) {
                    int position = (column - 1) >> 1;
                    if (heap[position] <= heap[column]) break;
                    int target = heap[position]; heap[position] = heap[column]; heap[column] = target;
                    column = position;
                }
            }
            sum += currentSpeed;
            // Performance with the current efficiency as the minimum.
            long perf = sum * eff;
            if (Long.compareUnsigned(perf, best) > 0) best = perf;
        }
        return (int) Long.remainderUnsigned(best, 1_000_000_007L);
    }
}
