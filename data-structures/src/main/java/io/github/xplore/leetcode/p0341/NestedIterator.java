package io.github.xplore.leetcode.p0341;

import java.util.*;
import java.math.*;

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
            if (!stack.peek().hasNext()) { stack.pop(); continue; }
            NestedInteger item = stack.peek().next();
            if (item.isInteger()) { cached = item.getInteger(); return true; }
            stack.push(item.getList().iterator());
        }
        return false;
    }
}
