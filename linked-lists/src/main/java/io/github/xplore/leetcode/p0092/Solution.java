package io.github.xplore.leetcode.p0092;

import java.util.*;
import java.math.*;

// Approach: one pass head insertion.
// Walk to the node before 'left', then repeatedly move the node after 'first' to the front of the reversed segment.
// Time: O(n), Space: O(1).
public class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        // Dummy handles reversing from the first node.
        ListNode dummy = new ListNode(0, head);
        ListNode before = dummy;
        for (int position = 1; position < left; position++) before = before.next;
        ListNode first = before.next;
        // Move the next node to just after 'before' (head insertion), growing the reversed segment.
        for (int step = 0; step < right - left; step++) {
            ListNode moved = first.next;
            first.next = moved.next;
            moved.next = before.next;
            before.next = moved;
        }
        return dummy.next;
    }
}
