package io.github.xplore.leetcode.p0284;

import java.util.*;
import java.math.*;

// Approach: cache the next element when peek() is called.
// Time: O(1) per operation, Space: O(1).
import java.util.Iterator;
public class PeekingIterator implements Iterator<Integer> {
    private final Iterator<Integer> iterator;
    private Integer cached;
    private boolean buffered;
    public PeekingIterator(Iterator<Integer> iterator) {
        this.iterator = iterator;
    }
    public Integer peek() {
        // Fetch and buffer the next element the first time we peek.
        if (!buffered) {
            cached = iterator.next();
            buffered = true;
        }
        return cached;
    }
    @Override
    public Integer next() {
        // If something is buffered return it, otherwise read from the iterator.
        if (!buffered) return iterator.next();
        buffered = false;
        Integer result = cached;
        cached = null;
        return result;
    }
    @Override
    public boolean hasNext() {
        return buffered || iterator.hasNext();
    }
}
