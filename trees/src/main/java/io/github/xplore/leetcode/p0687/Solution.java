package io.github.xplore.leetcode.p0687;

import java.util.*;
import java.math.*;

// Approach: post-order DFS returning the longest univalue path going down from each node; the path through a node is left + right.
// Time: O(n), Space: O(h).
public class Solution {
 private int best;
 public int longestUnivaluePath(TreeNode root){best=0;length(root);return best;}
 private int length(TreeNode node){
  if(node==null)return 0;
  int left=length(node.left),right=length(node.right);
  // Extend a child's path only if it has the same value.
  left=node.left!=null && node.left.val==node.val?left+1:0;
  right=node.right!=null && node.right.val==node.val?right+1:0;
  // Update the answer with the path bending at this node.
  best=Math.max(best,left+right);return Math.max(left,right);
 }
}
