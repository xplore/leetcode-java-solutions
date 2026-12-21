package io.github.xplore.leetcode.p0138;

import java.util.*;
import java.math.*;

// Approach: interleave copies with the originals, set random pointers, then split the lists apart.
// Time: O(n), Space: O(1) extra.
public class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) return null;
        // Step 1: insert a copy after each original node.
        for (Node node = head; node != null;) {
            Node copy = new Node(node.val);
            copy.next = node.next;
            node.next = copy;
            node = copy.next;
        }
        // Step 2: the copy's random is the copy of the original's random.
        for (Node node = head; node != null; node = node.next.next) {
            node.next.random = node.random == null ? null : node.random.next;
        }
        // Step 3: separate the copy list from the original list.
        Node result = head.next;
        for (Node node = head; node != null;) {
            Node copy = node.next;
            node.next = copy.next;
            copy.next = node.next == null ? null : node.next.next;
            node = node.next;
        }
        return result;
    }
}
