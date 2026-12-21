package io.github.xplore.leetcode.p0328;

import java.util.*;
import java.math.*;

// Approach: relink odd-position nodes and even-position nodes into two lists, then join them.
// Time: O(n), Space: O(1).
public class Solution {
    public ListNode oddEvenList(ListNode head) {
        if (head == null) return null;
        ListNode odd = head, even = head.next, evenHead = even;
        while (even != null && even.next != null) {
            odd.next = even.next;
            odd = odd.next;
            even.next = odd.next;
            even = even.next;
        }
        // Append the even list after the odd list.
        odd.next = evenHead;
        return head;
    }
}
