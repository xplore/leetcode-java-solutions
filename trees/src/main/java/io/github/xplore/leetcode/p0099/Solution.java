package io.github.xplore.leetcode.p0099;

import java.util.*;
import java.math.*;

public class Solution {
    public void recoverTree(TreeNode root) {
        TreeNode current = root, previous = null, first = null, second = null;
        while (current != null) {
            if (current.left != null) {
                TreeNode predecessor = current.left;
                while (predecessor.right != null && predecessor.right != current) predecessor = predecessor.right;
                if (predecessor.right == null) {
                    predecessor.right = current;
                    current = current.left;
                    continue;
                }
                predecessor.right = null;
            }
            if (previous != null && previous.val > current.val) {
                if (first == null) first = previous;
                second = current;
            }
            previous = current;
            current = current.right;
        }
        int value = first.val;
        first.val = second.val;
        second.val = value;
    }
}
