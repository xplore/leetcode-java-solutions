package io.github.xplore.leetcode.p0023;

import java.util.*;
import java.math.*;

public class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        for (int width = 1; width < lists.length; width *= 2) {
            for (int i = 0; i + width < lists.length; i += 2 * width) {
                lists[i] = merge(lists[i], lists[i + width]);
            }
        }
        return lists.length == 0 ? null : lists[0];
    }
    private ListNode merge(ListNode a, ListNode b) {
        if (a == null) return b;
        if (b == null) return a;
        if (a.val > b.val) {
            ListNode swap = a;
            a = b;
            b = swap;
        }
        ListNode head = a;
        ListNode tail = a;
        a = a.next;
        while (a != null && b != null) {
            if (a.val <= b.val) {
                tail.next = a;
                a = a.next;
            } else {
                tail.next = b;
                b = b.next;
            }
            tail = tail.next;
        }
        tail.next = a == null ? b : a;
        return head;
    }
}
