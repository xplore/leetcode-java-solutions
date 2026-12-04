package io.github.xplore.leetcode.p0092;

import java.util.*;
import java.math.*;

public class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy = new ListNode(0, head);
        ListNode before = dummy;
        for (int position = 1; position < left; position++) before = before.next;
        ListNode first = before.next;
        for (int step = 0; step < right - left; step++) {
            ListNode moved = first.next;
            first.next = moved.next;
            moved.next = before.next;
            before.next = moved;
        }
        return dummy.next;
    }
}
