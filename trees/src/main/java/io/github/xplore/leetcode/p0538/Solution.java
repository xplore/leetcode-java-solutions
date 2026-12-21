package io.github.xplore.leetcode.p0538;

import java.util.*;
import java.math.*;

// Approach: reverse in-order Morris traversal (right, node, left) keeping a running sum, with no recursion or stack.
// Time: O(n), Space: O(1).
public class Solution {
 public TreeNode convertBST(TreeNode root) {
  TreeNode current=root;int sum=0;
  while(current!=null){
   // No right subtree: visit the node.
   if(current.right==null){
    sum+=current.val;current.val=sum;current=current.left;
   }else{
    TreeNode next=current.right;
    // Find the in-order predecessor in the reversed order (leftmost of the right subtree).
    while(next.left!=null && next.left!=current)next=next.left;
    // Create a temporary thread back to the current node.
    if(next.left==null){next.left=current;current=current.right;}
    else{
     // Thread exists: remove it and visit the node.
     next.left=null;sum+=current.val;current.val=sum;current=current.left;
    }
   }
  }
  return root;
 }
}
