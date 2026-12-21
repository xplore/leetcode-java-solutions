package io.github.xplore.leetcode.p0024;

import java.util.*;
import java.math.*;

// Approach: iterate through the list swapping each adjacent pair by relinking pointers; a dummy head simplifies the first pair.
// Time: O(n), Space: O(1).
public class Solution {
    public ListNode swapPairs(ListNode head) {
        // Dummy node before the head.
        ListNode dummy = new ListNode(0, head);
        ListNode before = dummy;
        // While a full pair remains after 'before'.
        while (before.next != null && before.next.next != null) {
            ListNode first = before.next;
            ListNode second = first.next;
            // Relink: before -> second -> first -> rest.
            first.next = second.next;
            second.next = first;
            before.next = second;
            // Advance to the end of the swapped pair.
            before = first;
        }
        return dummy.next;
    }
}
