package io.github.xplore.leetcode.p0143;

import java.util.*;
import java.math.*;

public class Solution {
    public void reorderList(ListNode head) {
        if (head == null || head.next == null) return;
        ListNode slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode current = slow.next, reversed = null;
        slow.next = null;
        while (current != null) {
            ListNode next = current.next;
            current.next = reversed;
            reversed = current;
            current = next;
        }
        ListNode first = head;
        while (reversed != null) {
            ListNode nextFirst = first.next, nextSecond = reversed.next;
            first.next = reversed;
            reversed.next = nextFirst;
            first = nextFirst;
            reversed = nextSecond;
        }
    }
}
