package io.github.xplore.leetcode.p0117;

import java.util.*;
import java.math.*;

public class Solution {
    public Node connect(Node root) {
        Node dummy = new Node(0);
        for (Node level = root; level != null;) {
            dummy.next = null;
            Node tail = dummy;
            for (Node node = level; node != null; node = node.next) {
                if (node.left != null) {
                    tail.next = node.left;
                    tail = tail.next;
                }
                if (node.right != null) {
                    tail.next = node.right;
                    tail = tail.next;
                }
            }
            tail.next = null;
            level = dummy.next;
        }
        return root;
    }
}
