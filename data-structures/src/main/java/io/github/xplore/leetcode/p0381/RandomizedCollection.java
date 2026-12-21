package io.github.xplore.leetcode.p0381;

import java.util.*;
import java.math.*;

// Approach: list of values plus a map from value to the set of its positions.
// Removal swaps the removed position with the last element and updates the positions of the moved value.
// Time: O(1) average, Space: O(n).
import java.util.*;
public class RandomizedCollection {
    private final List<Integer> values = new ArrayList<>();
    private final Map<Integer, Set<Integer>> indices = new HashMap<>();
    private final Random random = new Random();
    public RandomizedCollection() {}
    public boolean insert(int val) {
        Set<Integer> positions = indices.computeIfAbsent(val, key -> new HashSet<>());
        // True if this value was not present before.
        boolean first = positions.isEmpty();
        positions.add(values.size());
        values.add(val);
        return first;
    }
    public boolean remove(int val) {
        Set<Integer> positions = indices.get(val);
        if (positions == null) return false;
        // Pick any position of the value to remove.
        int index = positions.iterator().next();
        int lastIndex = values.size() - 1;
        int lastValue = values.get(lastIndex);
        positions.remove(index);
        // Move the last element into the freed position and fix its recorded index.
        if (index != lastIndex) {
            values.set(index, lastValue);
            Set<Integer> lastPositions = indices.get(lastValue);
            lastPositions.remove(lastIndex);
            lastPositions.add(index);
        }
        values.remove(lastIndex);
        if (positions.isEmpty()) indices.remove(val);
        return true;
    }
    public int getRandom() {
        return values.get(random.nextInt(values.size()));
    }
}
