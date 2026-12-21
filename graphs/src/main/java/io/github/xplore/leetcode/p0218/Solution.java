package io.github.xplore.leetcode.p0218;

import java.util.*;
import java.math.*;

// Approach: sweep line using a max-heap of active buildings ordered by height.
// At each important x (a building start or the earliest end), pop ended buildings and compare the top height with the last skyline point.
// Time: O(n log n), Space: O(n).
import java.util.*;
public class Solution {
    public List<List<Integer>> getSkyline(int[][] buildings) {
        List<List<Integer>> result = new ArrayList<>();
        // Active buildings: max-heap by height.
        PriorityQueue<int[]> active = new PriorityQueue<>((first, second) -> Integer.compare(second[2], first[2]));
        int index = 0;
        while (index < buildings.length || !active.isEmpty()) {
            int position;
            // Next event is a building start (at or before the earliest end): add all buildings starting here.
            if (active.isEmpty() || (index < buildings.length && buildings[index][0] <= active.peek()[1])) {
                position = buildings[index][0];
                while (index < buildings.length && buildings[index][0] == position) active.add(buildings[index++]);
            } else {
                // Otherwise the next event is the earliest building end.
                position = active.peek()[1];
            }
            // Remove buildings that ended by this x.
            while (!active.isEmpty() && active.peek()[1] <= position) active.remove();
            int height = active.isEmpty() ? 0 : active.peek()[2];
            // Add a skyline point only when the height changes.
            if (result.isEmpty() || result.get(result.size() - 1).get(1) != height) {
                result.add(Arrays.asList(position, height));
            }
        }
        return result;
    }
}
