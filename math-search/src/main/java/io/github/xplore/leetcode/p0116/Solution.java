package io.github.xplore.leetcode.p0116;

import java.util.*;
import java.math.*;

public class Solution {
    public Node connect(Node root) {
        if (root == null) return null;
        for (Node level = root; level.left != null; level = level.left) {
            for (Node node = level; node != null; node = node.next) {
                node.left.next = node.right;
                node.right.next = node.next == null ? null : node.next.left;
            }
        }
        return root;
    }
}
