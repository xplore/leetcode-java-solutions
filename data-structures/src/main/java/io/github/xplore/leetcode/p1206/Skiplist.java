package io.github.xplore.leetcode.p1206;

import java.util.*;
import java.math.*;

// Approach: skip list with MAX_LEVEL linked layers; each node gets a random height (xorshift generator, p = 1/4 per level). Operations walk from the top layer down.
// Time: O(log n) expected, Space: O(n).
import java.util.*;

public class Skiplist {
    private static final int MAX_LEVEL = 16;

    private static final class Node {
        final int val;
        final Node[] next;
        Node(int val, int level) {
            this.val = val;
            this.next = new Node[level];
        }
    }

    // Sentinel head.
    private final Node head = new Node(-1, MAX_LEVEL);
    private int level = 1;
    private int seed = 0x2545F491;

    public Skiplist() {
    }

    // Random height using a xorshift generator.
    private int randomLevel() {
        int otherLevel = 1;
        while (otherLevel < MAX_LEVEL) {
            seed ^= seed << 13;
            seed ^= seed >>> 17;
            seed ^= seed << 5;
            if ((seed & 3) != 0) break;
            otherLevel++;
        }
        return otherLevel;
    }

    // Move right while next values are smaller, then drop down a level.
    public boolean search(int target) {
        Node cur = head;
        for (int index = level - 1; index >= 0; index--) {
            while (cur.next[index] != null && cur.next[index].val < target) cur = cur.next[index];
        }
        cur = cur.next[0];
        return cur != null && cur.val == target;
    }

    public void add(int num) {
        // update[i] = last node before the insertion point on layer i.
        Node[] update = new Node[MAX_LEVEL];
        Node cur = head;
        for (int index = level - 1; index >= 0; index--) {
            while (cur.next[index] != null && cur.next[index].val < num) cur = cur.next[index];
            update[index] = cur;
        }
        // Link the new node into each of its layers.
        int otherLevel = randomLevel();
        if (otherLevel > level) {
            for (int index = level; index < otherLevel; index++) update[index] = head;
            level = otherLevel;
        }
        Node node = new Node(num, otherLevel);
        for (int index = 0; index < otherLevel; index++) {
            node.next[index] = update[index].next[index];
            update[index].next[index] = node;
        }
    }

    public boolean erase(int num) {
        Node[] update = new Node[MAX_LEVEL];
        Node cur = head;
        for (int index = level - 1; index >= 0; index--) {
            while (cur.next[index] != null && cur.next[index].val < num) cur = cur.next[index];
            update[index] = cur;
        }
        // Not present.
        Node target = cur.next[0];
        if (target == null || target.val != num) return false;
        // Unlink the node from every layer; shrink the level if empty.
        for (int index = 0; index < level; index++) {
            if (update[index].next[index] != target) break;
            update[index].next[index] = target.next[index];
        }
        while (level > 1 && head.next[level - 1] == null) level--;
        return true;
    }
}
