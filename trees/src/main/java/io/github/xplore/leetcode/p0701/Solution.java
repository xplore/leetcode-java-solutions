package io.github.xplore.leetcode.p0701;

import java.util.*;
import java.math.*;

// Approach: walk down from the root following BST order and attach the new value where a child is missing.
// Time: O(h), Space: O(1).
public class Solution {
 public TreeNode insertIntoBST(TreeNode root,int val) {
  if(root==null)return new TreeNode(val);
  TreeNode current=root;
  while(true){
   if(val<current.val){
    if(current.left==null){current.left=new TreeNode(val);break;}
    current=current.left;
   }else{
    if(current.right==null){current.right=new TreeNode(val);break;}
    current=current.right;
   }
  }
  return root;
 }
}
