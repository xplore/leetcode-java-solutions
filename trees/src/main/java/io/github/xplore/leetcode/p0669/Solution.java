package io.github.xplore.leetcode.p0669;

import java.util.*;
import java.math.*;

// Approach: first move the root into the valid range, then fix the left spine (drop nodes below low) and the right spine (drop nodes above high).
// Time: O(h), Space: O(1).
public class Solution {
 public TreeNode trimBST(TreeNode root,int low,int high) {
  // Find a root inside [low, high].
  while(root!=null && (root.val<low || root.val>high))
   root=root.val<low?root.right:root.left;
  if(root==null)return null;
  // Left spine: remove nodes smaller than low.
  for(TreeNode node=root;node!=null;node=node.left)
   while(node.left!=null && node.left.val<low)node.left=node.left.right;
  // Right spine: remove nodes larger than high.
  for(TreeNode node=root;node!=null;node=node.right)
   while(node.right!=null && node.right.val>high)node.right=node.right.left;
  return root;
 }
}
