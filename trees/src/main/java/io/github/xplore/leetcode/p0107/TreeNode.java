package io.github.xplore.leetcode.p0107;

/** Local equivalent of a LeetCode-provided type. */
public class TreeNode {
    public int val;
    public TreeNode left, right;
    public TreeNode() {}
    public TreeNode(int val) { this.val = val; }
    public TreeNode(int val, TreeNode left, TreeNode right) { this.val=val; this.left=left; this.right=right; }
}
