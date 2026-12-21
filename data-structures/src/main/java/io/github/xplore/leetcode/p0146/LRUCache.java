package io.github.xplore.leetcode.p0146;

import java.util.*;
import java.math.*;

// Approach: a LinkedHashMap in access order keeps entries ordered from least to most recently used.
// When the capacity is exceeded, remove the first (oldest) entry.
// Time: O(1) per operation, Space: O(capacity).
import java.util.*;
public class LRUCache {
    private final int capacity;
    private final LinkedHashMap<Integer, Integer> values;
    public LRUCache(int capacity) {
        this.capacity = capacity;
        // 'true' = access order: get() and put() move the entry to the end.
        values = new LinkedHashMap<>(capacity, 0.75f, true);
    }
    public int get(int key) {
        return values.getOrDefault(key, -1);
    }
    public void put(int key, int value) {
        values.put(key, value);
        // Over capacity: evict the least recently used entry.
        if (values.size() > capacity) {
            Iterator<Integer> oldest = values.keySet().iterator();
            oldest.next();
            oldest.remove();
        }
    }
}
