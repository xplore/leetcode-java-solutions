package io.github.xplore.leetcode.p1206;

import java.util.*;
import java.math.*;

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

    private final Node head = new Node(-1, MAX_LEVEL);
    private int level = 1;
    private int seed = 0x2545F491;

    public Skiplist() {
    }

    private int randomLevel() {
        int lv = 1;
        while (lv < MAX_LEVEL) {
            seed ^= seed << 13;
            seed ^= seed >>> 17;
            seed ^= seed << 5;
            if ((seed & 3) != 0) break;
            lv++;
        }
        return lv;
    }

    public boolean search(int target) {
        Node cur = head;
        for (int i = level - 1; i >= 0; i--) {
            while (cur.next[i] != null && cur.next[i].val < target) cur = cur.next[i];
        }
        cur = cur.next[0];
        return cur != null && cur.val == target;
    }

    public void add(int num) {
        Node[] update = new Node[MAX_LEVEL];
        Node cur = head;
        for (int i = level - 1; i >= 0; i--) {
            while (cur.next[i] != null && cur.next[i].val < num) cur = cur.next[i];
            update[i] = cur;
        }
        int lv = randomLevel();
        if (lv > level) {
            for (int i = level; i < lv; i++) update[i] = head;
            level = lv;
        }
        Node node = new Node(num, lv);
        for (int i = 0; i < lv; i++) {
            node.next[i] = update[i].next[i];
            update[i].next[i] = node;
        }
    }

    public boolean erase(int num) {
        Node[] update = new Node[MAX_LEVEL];
        Node cur = head;
        for (int i = level - 1; i >= 0; i--) {
            while (cur.next[i] != null && cur.next[i].val < num) cur = cur.next[i];
            update[i] = cur;
        }
        Node target = cur.next[0];
        if (target == null || target.val != num) return false;
        for (int i = 0; i < level; i++) {
            if (update[i].next[i] != target) break;
            update[i].next[i] = target.next[i];
        }
        while (level > 1 && head.next[level - 1] == null) level--;
        return true;
    }
}
