package io.github.xplore.leetcode.p0341;

import java.util.*;
import java.math.*;

// Approach: keep a stack of iterators over nested lists; hasNext() advances until it finds an integer and caches it.
// Time: O(1) amortised per call, Space: O(depth).
public class NestedIterator implements Iterator<Integer> {
    private final Deque<Iterator<NestedInteger>> stack = new ArrayDeque<>();
    private Integer cached;
    public NestedIterator(List<NestedInteger> nestedList) {
        stack.push(nestedList.iterator());
    }
    public Integer next() {
        if (!hasNext()) throw new java.util.NoSuchElementException();
        Integer result = cached;
        cached = null;
        return result;
    }
    public boolean hasNext() {
        if (cached != null) return true;
        while (!stack.isEmpty()) {
            // Finished this list: go back to the parent list.
            if (!stack.peek().hasNext()) { stack.pop(); continue; }
            NestedInteger item = stack.peek().next();
            // An integer: cache it and report it is available.
            if (item.isInteger()) { cached = item.getInteger(); return true; }
            // A nested list: descend into it.
            stack.push(item.getList().iterator());
        }
        return false;
    }
}
