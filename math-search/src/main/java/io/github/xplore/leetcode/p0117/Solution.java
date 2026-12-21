package io.github.xplore.leetcode.p0117;

import java.util.*;
import java.math.*;

// Approach: level by level, using a dummy head to build the next level's linked list through 'next' pointers.
// Time: O(n), Space: O(1).
public class Solution {
    public Node connect(Node root) {
        Node dummy = new Node(0);
        for (Node level = root; level != null;) {
            // Start a fresh dummy chain for the next level.
            dummy.next = null;
            Node tail = dummy;
            for (Node node = level; node != null; node = node.next) {
                // Append existing children of each node on this level to the chain.
                if (node.left != null) {
                    tail.next = node.left;
                    tail = tail.next;
                }
                if (node.right != null) {
                    tail.next = node.right;
                    tail = tail.next;
                }
            }
            tail.next = null;
            // The next level starts at the first chained node.
            level = dummy.next;
        }
        return root;
    }
}
