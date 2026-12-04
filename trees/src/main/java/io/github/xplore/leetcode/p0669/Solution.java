package io.github.xplore.leetcode.p0669;

import java.util.*;
import java.math.*;

public class Solution {
 public TreeNode trimBST(TreeNode root,int low,int high) {
  while(root!=null && (root.val<low || root.val>high))
   root=root.val<low?root.right:root.left;
  if(root==null)return null;
  for(TreeNode node=root;node!=null;node=node.left)
   while(node.left!=null && node.left.val<low)node.left=node.left.right;
  for(TreeNode node=root;node!=null;node=node.right)
   while(node.right!=null && node.right.val>high)node.right=node.right.left;
  return root;
 }
}
