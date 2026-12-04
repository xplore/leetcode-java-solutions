package io.github.xplore.leetcode.p0450;

import java.util.*;
import java.math.*;

public class Solution {
 public TreeNode deleteNode(TreeNode root,int key) {
  TreeNode parent=null,node=root;
  while(node!=null && node.val!=key){
   parent=node;node=key<node.val?node.left:node.right;
  }
  if(node==null)return root;
  if(node.left!=null && node.right!=null){
   TreeNode successorParent=node,successor=node.right;
   while(successor.left!=null){successorParent=successor;successor=successor.left;}
   node.val=successor.val;parent=successorParent;node=successor;
  }
  TreeNode replacement=node.left!=null?node.left:node.right;
  if(parent==null)return replacement;
  if(parent.left==node)parent.left=replacement;else parent.right=replacement;
  return root;
 }
}
