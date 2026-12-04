package io.github.xplore.leetcode.p0148;

import java.util.*;
import java.math.*;

public class Solution {
    public ListNode sortList(ListNode head) {
        int length = 0;
        for (ListNode node = head; node != null; node = node.next) length++;
        ListNode dummy = new ListNode(0, head);
        for (int width = 1; width < length; width *= 2) {
            ListNode current = dummy.next, tail = dummy;
            while (current != null) {
                ListNode left = current;
                ListNode right = split(left, width);
                current = split(right, width);
                while (left != null && right != null) {
                    if (left.val <= right.val) {
                        tail.next = left;
                        left = left.next;
                    } else {
                        tail.next = right;
                        right = right.next;
                    }
                    tail = tail.next;
                }
                tail.next = left == null ? right : left;
                while (tail.next != null) tail = tail.next;
            }
        }
        return dummy.next;
    }
    private ListNode split(ListNode head, int width) {
        if (head == null) return null;
        for (int i = 1; i < width && head.next != null; i++) head = head.next;
        ListNode next = head.next;
        head.next = null;
        return next;
    }
}
