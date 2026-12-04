package io.github.xplore.leetcode.p0147;

import java.util.*;
import java.math.*;

public class Solution {
    public ListNode insertionSortList(ListNode head) {
        if (head == null) return null;
        ListNode dummy = new ListNode(0, head);
        ListNode sortedTail = head;
        while (sortedTail.next != null) {
            ListNode node = sortedTail.next;
            if (sortedTail.val <= node.val) {
                sortedTail = node;
                continue;
            }
            ListNode before = dummy;
            while (before.next.val <= node.val) before = before.next;
            sortedTail.next = node.next;
            node.next = before.next;
            before.next = node;
        }
        return dummy.next;
    }
}
