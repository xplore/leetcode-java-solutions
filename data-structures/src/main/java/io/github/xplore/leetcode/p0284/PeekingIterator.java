package io.github.xplore.leetcode.p0284;

import java.util.*;
import java.math.*;

import java.util.Iterator;
public class PeekingIterator implements Iterator<Integer> {
    private final Iterator<Integer> iterator;
    private Integer cached;
    private boolean buffered;
    public PeekingIterator(Iterator<Integer> iterator) {
        this.iterator = iterator;
    }
    public Integer peek() {
        if (!buffered) {
            cached = iterator.next();
            buffered = true;
        }
        return cached;
    }
    @Override
    public Integer next() {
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
