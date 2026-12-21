package io.github.xplore.leetcode.p0061;

import java.util.*;
import java.math.*;

// Approach: make the list circular, then cut it at the new tail.
// Compute the length, rotate by k % length, find the node (length - k) steps from the head, and break the ring after it.
// Time: O(n), Space: O(1).
public class Solution {
    public ListNode rotateRight(ListNode head, int rotation) {
        if (head == null || head.next == null) return head;
        // Find the length and the tail.
        int length = 1;
        ListNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
            length++;
        }
        // Rotating by a multiple of the length changes nothing.
        rotation %= length;
        if (rotation == 0) return head;
        // Close the list into a ring.
        tail.next = head;
        // Walk to the new tail (length - k steps from the old head).
        for (int steps = 0; steps < length - rotation; steps++) tail = tail.next;
        ListNode result = tail.next;
        // Break the ring: new head is the node after the new tail.
        tail.next = null;
        return result;
    }
}
