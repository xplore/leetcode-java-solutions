package io.github.xplore.leetcode.p1354;

import java.util.*;
import java.math.*;

// Approach: work backwards from the target with a max-heap: the largest value must have been created as the sum of the others, so replace it with its value modulo the rest.
// Time: O(n log n + log(max)), Space: O(n).
import java.util.*;

public class Solution {
    public boolean isPossible(int[] target) {
        // A single element must already be 1.
        if (target.length == 1) return target[0] == 1;
        long sum = 0;
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());
        for (int xCoordinate : target) {
            sum += xCoordinate;
            heap.add(xCoordinate);
        }
        // Reverse the process starting from the largest element.
        while (heap.peek() > 1) {
            int maximum = heap.poll();
            // rest = sum of all other elements.
            long rest = sum - maximum;
            if (rest == 1) return true;
            // The largest must exceed the rest, otherwise it could not have been built.
            if (rest >= maximum) return false;
            // Undo many steps at once using modulo.
            int newValue = (int) (maximum % rest);
            if (newValue == 0) return false;
            sum = rest + newValue;
            heap.add(newValue);
        }
        return true;
    }
}
