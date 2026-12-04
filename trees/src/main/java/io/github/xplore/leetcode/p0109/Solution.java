package io.github.xplore.leetcode.p0109;

import java.util.*;
import java.math.*;

public class Solution {
    private ListNode current;
    public TreeNode sortedListToBST(ListNode head) {
        int length = 0;
        for (ListNode node = head; node != null; node = node.next) length++;
        current = head;
        return build(length);
    }
    private TreeNode build(int length) {
        if (length == 0) return null;
        TreeNode left = build(length / 2);
        TreeNode root = new TreeNode(current.val);
        current = current.next;
        root.left = left;
        root.right = build(length - length / 2 - 1);
        return root;
    }
}
