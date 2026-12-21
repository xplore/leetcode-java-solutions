package io.github.xplore.leetcode.p0147;

import java.util.*;
import java.math.*;

// Approach: insertion sort on the linked list.
// Keep a sorted prefix; each next node is either already in place (>= tail) or is inserted at its position from the start.
// Time: O(n^2), Space: O(1).
public class Solution {
    public ListNode insertionSortList(ListNode head) {
        if (head == null) return null;
        ListNode dummy = new ListNode(0, head);
        ListNode sortedTail = head;
        while (sortedTail.next != null) {
            ListNode node = sortedTail.next;
            // Already in order: extend the sorted part.
            if (sortedTail.val <= node.val) {
                sortedTail = node;
                continue;
            }
            // Find the insertion point and move the node there.
            ListNode before = dummy;
            while (before.next.val <= node.val) before = before.next;
            sortedTail.next = node.next;
            node.next = before.next;
            before.next = node;
        }
        return dummy.next;
    }
}
