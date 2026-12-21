package io.github.xplore.leetcode.p1345;

import java.util.*;
import java.math.*;

// Approach: BFS over indices; neighbours are i-1, i+1 and every index with the same value. After using a value's group once it is removed from the map to avoid rescans.
// Time: O(n), Space: O(n).
import java.util.*;

public class Solution {
    public int minJumps(int[] arr) {
        int arrLength = arr.length;
        if (arrLength == 1) return 0;
        // Group indices by value.
        HashMap<Integer, List<Integer>> map = new HashMap<>();
        for (int arrIndex = 0; arrIndex < arrLength; arrIndex++) {
            map.computeIfAbsent(arr[arrIndex], key -> new ArrayList<>()).add(arrIndex);
        }
        boolean[] seen = new boolean[arrLength];
        int[] queue = new int[arrLength];
        int head = 0, tail = 0;
        queue[tail++] = 0;
        seen[0] = true;
        int steps = 0;
        while (head < tail) {
            // Each loop is one BFS level = one jump.
            int size = tail - head;
            steps++;
            for (int sum = 0; sum < size; sum++) {
                int index = queue[head++];
                List<Integer> same = map.get(arr[index]);
                // Jump to every index with the same value, once.
                if (same != null) {
                    for (int innerIndex : same) {
                        if (!seen[innerIndex]) {
                            if (innerIndex == arrLength - 1) return steps;
                            seen[innerIndex] = true;
                            queue[tail++] = innerIndex;
                        }
                    }
                    // Group used up: remove it so it is not scanned again.
                    map.remove(arr[index]);
                }
                // Step right.
                if (index + 1 < arrLength && !seen[index + 1]) {
                    if (index + 1 == arrLength - 1) return steps;
                    seen[index + 1] = true;
                    queue[tail++] = index + 1;
                }
                // Step left.
                if (index - 1 >= 0 && !seen[index - 1]) {
                    seen[index - 1] = true;
                    queue[tail++] = index - 1;
                }
            }
        }
        return steps;
    }
}
