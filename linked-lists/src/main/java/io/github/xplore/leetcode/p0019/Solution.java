package io.github.xplore.leetcode.p0019;

import java.util.*;
import java.math.*;

// Approach: two pointers with a gap.
// Move 'fast' n steps ahead, then advance both until 'fast' reaches the last node; 'slow' then stands just before the node to delete.
// A dummy head handles removing the first node. Time: O(length), Space: O(1).
public class Solution {
    public ListNode removeNthFromEnd(ListNode head, int fromEnd) {
        // Dummy node in front so removing the head needs no special case.
        ListNode dummy = new ListNode(0, head);
        ListNode fast = dummy, slow = dummy;
        // Create a gap of n nodes between fast and slow.
        for (int index = 0; index < fromEnd; index++) fast = fast.next;
        // Move both until fast is at the tail; slow is then right before the target.
        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }
        // Unlink the n-th node from the end.
        slow.next = slow.next.next;
        return dummy.next;
    }
}
