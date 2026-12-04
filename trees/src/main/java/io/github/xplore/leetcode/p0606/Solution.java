package io.github.xplore.leetcode.p0606;

import java.util.*;
import java.math.*;

public class Solution {
 public String tree2str(TreeNode root) {
  StringBuilder result=new StringBuilder();
  append(root,result);return result.toString();
 }
 private void append(TreeNode node,StringBuilder result){
  result.append(node.val);
  if(node.left!=null || node.right!=null){
   result.append('(');
   if(node.left!=null)append(node.left,result);
   result.append(')');
  }
  if(node.right!=null){
   result.append('(');append(node.right,result);result.append(')');
  }
 }
}
