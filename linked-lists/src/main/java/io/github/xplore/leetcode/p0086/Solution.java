package io.github.xplore.leetcode.p0086;

import java.util.*;
import java.math.*;

// Approach: build two lists (nodes < x and nodes >= x) preserving order, then concatenate them.
// Time: O(n), Space: O(1).
public class Solution {
    public ListNode partition(ListNode head, int pivot) {
        // Dummy heads for the 'small' and 'large' lists.
        ListNode small = new ListNode(0), large = new ListNode(0);
        ListNode smallTail = small, largeTail = large;
        // Append each node to the matching list.
        while (head != null) {
            if (head.val < pivot) {
                smallTail.next = head;
                smallTail = head;
            } else {
                largeTail.next = head;
                largeTail = head;
            }
            head = head.next;
        }
        // Terminate the large list and attach it after the small list.
        largeTail.next = null;
        smallTail.next = large.next;
        return small.next;
    }
}
