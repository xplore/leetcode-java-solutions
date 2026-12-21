package io.github.xplore.leetcode.p0109;

import java.util.*;
import java.math.*;

// Approach: build the BST in-order while advancing a list pointer.
// The recursion builds the left half first, then takes the current list node as root, then the right half.
// Time: O(n), Space: O(log n).
public class Solution {
    private ListNode current;
    public TreeNode sortedListToBST(ListNode head) {
        int length = 0;
        // Count the nodes.
        for (ListNode node = head; node != null; node = node.next) length++;
        current = head;
        return build(length);
    }
    private TreeNode build(int length) {
        if (length == 0) return null;
        // Left subtree takes the first half of the nodes, consuming the list in order.
        TreeNode left = build(length / 2);
        // The next list node becomes the root.
        TreeNode root = new TreeNode(current.val);
        current = current.next;
        root.left = left;
        root.right = build(length - length / 2 - 1);
        return root;
    }
}
