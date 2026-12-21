package io.github.xplore.leetcode.p0023;

import java.util.*;
import java.math.*;

// Approach: merge the lists pairwise, doubling the merge distance each round (divide and conquer).
// Time: O(N log k) for N total nodes and k lists, Space: O(1) extra (merging reuses the nodes).
public class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        // width = distance between the two lists merged in this round.
        for (int width = 1; width < lists.length; width *= 2) {
            for (int index = 0; index + width < lists.length; index += 2 * width) {
                // Merge list[index] with its partner and keep the result at index.
                lists[index] = merge(lists[index], lists[index + width]);
            }
        }
        return lists.length == 0 ? null : lists[0];
    }
    // Merge two sorted lists in place.
    private ListNode merge(ListNode node, ListNode otherNode) {
        if (node == null) return otherNode;
        if (otherNode == null) return node;
        // Make 'node' the list with the smaller head.
        if (node.val > otherNode.val) {
            ListNode swap = node;
            node = otherNode;
            otherNode = swap;
        }
        // Head of the merged list; tail tracks its end.
        ListNode head = node;
        ListNode tail = node;
        node = node.next;
        // Repeatedly attach the smaller front node.
        while (node != null && otherNode != null) {
            if (node.val <= otherNode.val) {
                tail.next = node;
                node = node.next;
            } else {
                tail.next = otherNode;
                otherNode = otherNode.next;
            }
            tail = tail.next;
        }
        // Attach whatever remains.
        tail.next = node == null ? otherNode : node;
        return head;
    }
}
