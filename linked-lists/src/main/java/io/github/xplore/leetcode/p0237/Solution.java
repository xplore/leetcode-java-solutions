package io.github.xplore.leetcode.p0237;

import java.util.*;
import java.math.*;

public class Solution {
    public void deleteNode(ListNode node) {
        node.val = node.next.val;
        node.next = node.next.next;
    }
}
