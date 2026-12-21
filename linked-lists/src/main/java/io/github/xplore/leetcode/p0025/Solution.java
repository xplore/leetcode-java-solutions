package io.github.xplore.leetcode.p0025;

import java.util.*;
import java.math.*;

// Approach: reverse the list in groups of k using pointer manipulation.
// For each group we first check that k nodes exist, then reverse them in place and reconnect to the previous and next parts.
// Time: O(n), Space: O(1).
public class Solution {
    public ListNode reverseKGroup(ListNode head, int groupSize) {
        ListNode dummy = new ListNode(0, head);
        // 'before' is the node just ahead of the current group.
        ListNode before = dummy;
        while (true) {
            // Find the k-th node of the group; if there are fewer than k nodes we are done.
            ListNode last = before;
            for (int index = 0; index < groupSize && last != null; index++) {
                last = last.next;
            }
            if (last == null) return dummy.next;
            // Node after the group; reversed nodes will point towards it at the end.
            ListNode after = last.next;
            ListNode current = before.next;
            ListNode previous = after;
            // Reverse the group by flipping next pointers.
            while (current != after) {
                ListNode next = current.next;
                current.next = previous;
                previous = current;
                current = next;
            }
            // Reattach the reversed group and move to the next group.
            ListNode oldFirst = before.next;
            before.next = last;
            before = oldFirst;
        }
    }
}
