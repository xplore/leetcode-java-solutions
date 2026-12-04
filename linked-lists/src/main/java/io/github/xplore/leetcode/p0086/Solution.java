package io.github.xplore.leetcode.p0086;

import java.util.*;
import java.math.*;

public class Solution {
    public ListNode partition(ListNode head, int x) {
        ListNode small = new ListNode(0), large = new ListNode(0);
        ListNode smallTail = small, largeTail = large;
        while (head != null) {
            if (head.val < x) {
                smallTail.next = head;
                smallTail = head;
            } else {
                largeTail.next = head;
                largeTail = head;
            }
            head = head.next;
        }
        largeTail.next = null;
        smallTail.next = large.next;
        return small.next;
    }
}
