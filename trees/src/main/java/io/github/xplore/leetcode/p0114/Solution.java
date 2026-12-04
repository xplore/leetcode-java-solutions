package io.github.xplore.leetcode.p0114;

import java.util.*;
import java.math.*;

public class Solution {
    public void flatten(TreeNode root) {
        for (TreeNode node = root; node != null; node = node.right) {
            if (node.left == null) continue;
            TreeNode predecessor = node.left;
            while (predecessor.right != null) predecessor = predecessor.right;
            predecessor.right = node.right;
            node.right = node.left;
            node.left = null;
        }
    }
}
