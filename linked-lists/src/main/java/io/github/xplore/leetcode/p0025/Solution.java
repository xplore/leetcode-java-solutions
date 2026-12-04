package io.github.xplore.leetcode.p0025;

import java.util.*;
import java.math.*;

public class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0, head);
        ListNode before = dummy;
        while (true) {
            ListNode last = before;
            for (int i = 0; i < k && last != null; i++) {
                last = last.next;
            }
            if (last == null) return dummy.next;
            ListNode after = last.next;
            ListNode current = before.next;
            ListNode previous = after;
            while (current != after) {
                ListNode next = current.next;
                current.next = previous;
                previous = current;
                current = next;
            }
            ListNode oldFirst = before.next;
            before.next = last;
            before = oldFirst;
        }
    }
}
