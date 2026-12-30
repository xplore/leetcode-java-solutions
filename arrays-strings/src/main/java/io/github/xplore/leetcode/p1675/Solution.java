package io.github.xplore.leetcode.p1675;

import java.util.*;
import java.math.*;

// Approach: Double every odd number so all values can only be halved; keep them in a max-heap.
// Repeatedly halve the maximum while it is even, tracking the minimum and the best spread seen.
// Time: O(n log n log M), Space: O(n)
public class Solution {
    public int minimumDeviation(int[] nums) {
        int elementCount = nums.length;
        // Binary max-heap stored in a plain int array (1-based indexing avoided; 0-based used)
        int[] heap = new int[elementCount];
        int currentMinimum = Integer.MAX_VALUE;

        // Normalise: odd values are doubled so every value only needs to shrink
        for (int position = 0; position < elementCount; position++) {
            int value = nums[position];
            if ((value & 1) == 1) {
                value <<= 1;
            }
            heap[position] = value;
            if (value < currentMinimum) {
                currentMinimum = value;
            }
        }

        // Build the heap bottom-up in linear time
        for (int startIndex = elementCount / 2 - 1; startIndex >= 0; startIndex--) {
            siftDown(heap, elementCount, startIndex);
        }

        // Initial deviation after normalisation
        int bestDeviation = heap[0] - currentMinimum;

        // Halve the maximum while it is even; stop once the maximum is odd
        while ((heap[0] & 1) == 0) {
            int halved = heap[0] >> 1;
            if (halved < currentMinimum) {
                currentMinimum = halved;
            }
            // Replace the root with the halved value and restore heap order
            heap[0] = halved;
            siftDown(heap, elementCount, 0);
            int deviation = heap[0] - currentMinimum;
            if (deviation < bestDeviation) {
                bestDeviation = deviation;
            }
        }
        return bestDeviation;
    }

    // Moves the value at startIndex down until the max-heap property holds
    private static void siftDown(int[] heap, int heapSize, int startIndex) {
        int movingValue = heap[startIndex];
        int parentIndex = startIndex;
        while (true) {
            int leftChild = 2 * parentIndex + 1;
            if (leftChild >= heapSize) {
                break;
            }
            // Pick the larger child
            int largerChild = leftChild;
            if (leftChild + 1 < heapSize && heap[leftChild + 1] > heap[leftChild]) {
                largerChild = leftChild + 1;
            }
            if (heap[largerChild] <= movingValue) {
                break;
            }
            heap[parentIndex] = heap[largerChild];
            parentIndex = largerChild;
        }
        heap[parentIndex] = movingValue;
    }
}
