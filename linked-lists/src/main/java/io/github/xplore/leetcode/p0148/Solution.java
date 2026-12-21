package io.github.xplore.leetcode.p0148;

import java.util.*;
import java.math.*;

// Approach: bottom-up merge sort (iterative) on the linked list with runs of width 1, 2, 4, ...
// Time: O(n log n), Space: O(1).
public class Solution {
    public ListNode sortList(ListNode head) {
        int length = 0;
        for (ListNode node = head; node != null; node = node.next) length++;
        ListNode dummy = new ListNode(0, head);
        // Merge adjacent runs of 'width' nodes, doubling every pass.
        for (int width = 1; width < length; width *= 2) {
            ListNode current = dummy.next, tail = dummy;
            while (current != null) {
                ListNode left = current;
                // Cut off two runs of length 'width' and remember where the rest starts.
                ListNode right = split(left, width);
                current = split(right, width);
                // Standard merge of two sorted runs.
                while (left != null && right != null) {
                    if (left.val <= right.val) {
                        tail.next = left;
                        left = left.next;
                    } else {
                        tail.next = right;
                        right = right.next;
                    }
                    tail = tail.next;
                }
                tail.next = left == null ? right : left;
                while (tail.next != null) tail = tail.next;
            }
        }
        return dummy.next;
    }
    // Detach the first 'width' nodes and return the head of the remainder.
    private ListNode split(ListNode head, int width) {
        if (head == null) return null;
        for (int index = 1; index < width && head.next != null; index++) head = head.next;
        ListNode next = head.next;
        head.next = null;
        return next;
    }
}
