package io.github.xplore.leetcode.p0606;

import java.util.*;
import java.math.*;

// Approach: pre-order recursion. Always print the left parentheses when a right child exists (empty pair for a missing left child);
// omit an empty right pair.
// Time: O(n), Space: O(h).
public class Solution {
 public String tree2str(TreeNode root) {
  StringBuilder result=new StringBuilder();
  append(root,result);return result.toString();
 }
 private void append(TreeNode node,StringBuilder result){
  result.append(node.val);
  // Left part is needed if there is any child (empty '()' when only a right child exists).
  if(node.left!=null || node.right!=null){
   result.append('(');
   if(node.left!=null)append(node.left,result);
   result.append(')');
  }
  // Right child in its own parentheses.
  if(node.right!=null){
   result.append('(');append(node.right,result);result.append(')');
  }
 }
}
