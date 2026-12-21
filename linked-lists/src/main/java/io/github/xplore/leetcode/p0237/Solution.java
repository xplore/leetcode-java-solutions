package io.github.xplore.leetcode.p0237;

import java.util.*;
import java.math.*;

// Approach: we cannot reach the previous node, so copy the next node's value into this node and unlink the next node.
// Time: O(1), Space: O(1).
public class Solution {
    public void deleteNode(ListNode node) {
        node.val = node.next.val;
        node.next = node.next.next;
    }
}
