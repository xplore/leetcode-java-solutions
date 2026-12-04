package io.github.xplore.leetcode.p0061;

import java.util.*;
import java.math.*;

public class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null) return head;
        int length = 1;
        ListNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
            length++;
        }
        k %= length;
        if (k == 0) return head;
        tail.next = head;
        for (int steps = 0; steps < length - k; steps++) tail = tail.next;
        ListNode result = tail.next;
        tail.next = null;
        return result;
    }
}
