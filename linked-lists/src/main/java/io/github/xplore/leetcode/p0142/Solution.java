package io.github.xplore.leetcode.p0142;

import java.util.*;
import java.math.*;

// Approach: Floyd's cycle detection.
// When slow and fast meet, a pointer from the head and the slow pointer, moving one step at a time, meet at the cycle entry.
// Time: O(n), Space: O(1).
public class Solution {
    public ListNode detectCycle(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            // Cycle found: find its entry point.
            if (slow == fast) {
                ListNode entry = head;
                while (entry != slow) {
                    entry = entry.next;
                    slow = slow.next;
                }
                return entry;
            }
        }
        return null;
    }
}
