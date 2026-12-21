package io.github.xplore.leetcode.p0295;

import java.util.*;
import java.math.*;

// Approach: two heaps - a max-heap for the lower half and a min-heap for the upper half, kept balanced.
// Time: O(log n) per add, O(1) per median, Space: O(n).
import java.util.*;
public class MedianFinder {
    private final PriorityQueue<Integer> lower = new PriorityQueue<>(Comparator.reverseOrder());
    private final PriorityQueue<Integer> upper = new PriorityQueue<>();

    public MedianFinder() {}

    public void addNum(int num) {
        // Put the number into the correct half.
        if (lower.isEmpty() || num <= lower.peek()) lower.add(num);
        else upper.add(num);
        // Rebalance so the sizes differ by at most one (lower may be larger).
        if (lower.size() > upper.size() + 1) upper.add(lower.remove());
        else if (upper.size() > lower.size()) lower.add(upper.remove());
    }

    public double findMedian() {
        // Odd count: top of the larger half; even: average of both tops.
        if (lower.size() > upper.size()) return lower.peek();
        return ((long) lower.peek() + upper.peek()) / 2.0;
    }
}
