package io.github.xplore.leetcode.p0082;

import java.util.*;
import java.math.*;

// Approach: single pass with a dummy head and a 'previous' pointer.
// When a value repeats, skip every node holding it; otherwise advance the previous pointer.
// Time: O(n), Space: O(1).
public class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        // Dummy node handles duplicates at the head.
        ListNode dummy = new ListNode(0, head);
        ListNode previous = dummy;
        while (head != null) {
            // Current value is duplicated: skip all nodes holding it.
            if (head.next != null && head.val == head.next.val) {
                int duplicate = head.val;
                while (head != null && head.val == duplicate) head = head.next;
                previous.next = head;
            // Unique node: keep it.
            } else {
                previous = head;
                head = head.next;
            }
        }
        return dummy.next;
    }
}
