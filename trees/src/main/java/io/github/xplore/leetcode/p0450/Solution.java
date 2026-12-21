package io.github.xplore.leetcode.p0450;

import java.util.*;
import java.math.*;

// Approach: find the node (tracking its parent). With two children, copy the in-order successor's value into the node and delete the successor instead.
// Then splice out the node with at most one child.
// Time: O(h), Space: O(1).
public class Solution {
 public TreeNode deleteNode(TreeNode root,int key) {
  TreeNode parent=null,node=root;
  // Search for the key, remembering the parent.
  while(node!=null && node.val!=key){
   parent=node;node=key<node.val?node.left:node.right;
  }
  if(node==null)return root;
  // Two children: find the smallest node in the right subtree.
  if(node.left!=null && node.right!=null){
   TreeNode successorParent=node,successor=node.right;
   while(successor.left!=null){successorParent=successor;successor=successor.left;}
   node.val=successor.val;parent=successorParent;node=successor;
  }
  // Node now has at most one child: replace it by that child.
  TreeNode replacement=node.left!=null?node.left:node.right;
  if(parent==null)return replacement;
  if(parent.left==node)parent.left=replacement;else parent.right=replacement;
  return root;
 }
}
