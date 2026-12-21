package io.github.xplore.leetcode.p0116;

import java.util.*;
import java.math.*;

// Approach: use the already-built 'next' pointers of the level above to wire up the level below (perfect tree).
// Time: O(n), Space: O(1).
public class Solution {
    public Node connect(Node root) {
        if (root == null) return null;
        // 'level' is the leftmost node of each level; walk the level through its next pointers.
        for (Node level = root; level.left != null; level = level.left) {
            for (Node node = level; node != null; node = node.next) {
                // A node's left child points to its right child.
                node.left.next = node.right;
                // The right child points to the next node's left child (if any).
                node.right.next = node.next == null ? null : node.next.left;
            }
        }
        return root;
    }
}
