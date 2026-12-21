package io.github.xplore.leetcode.p0099;

import java.util.*;
import java.math.*;

// Approach: Morris in-order traversal (no recursion or stack).
// In a valid BST in-order is sorted; the two swapped nodes show up as order violations (first = larger one, second = smaller one).
// Finally swap their values.
// Time: O(n), Space: O(1).
public class Solution {
    public void recoverTree(TreeNode root) {
        TreeNode current = root, previous = null, first = null, second = null;
        // Thread the tree: link each node's in-order predecessor back to it.
        while (current != null) {
            if (current.left != null) {
                TreeNode predecessor = current.left;
                while (predecessor.right != null && predecessor.right != current) predecessor = predecessor.right;
                // First visit: create the thread and go left.
                if (predecessor.right == null) {
                    predecessor.right = current;
                    current = current.left;
                    continue;
                }
                // Second visit: remove the thread and process the node.
                predecessor.right = null;
            }
            // Detect an in-order violation (previous > current).
            if (previous != null && previous.val > current.val) {
                if (first == null) first = previous;
                second = current;
            }
            previous = current;
            current = current.right;
        }
        int value = first.val;
        first.val = second.val;
        second.val = value;
    }
}
