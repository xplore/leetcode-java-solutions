package io.github.xplore.leetcode.p0146;

import java.util.*;
import java.math.*;

import java.util.*;
public class LRUCache {
    private final int capacity;
    private final LinkedHashMap<Integer, Integer> values;
    public LRUCache(int capacity) {
        this.capacity = capacity;
        values = new LinkedHashMap<>(capacity, 0.75f, true);
    }
    public int get(int key) {
        return values.getOrDefault(key, -1);
    }
    public void put(int key, int value) {
        values.put(key, value);
        if (values.size() > capacity) {
            Iterator<Integer> oldest = values.keySet().iterator();
            oldest.next();
            oldest.remove();
        }
    }
}
