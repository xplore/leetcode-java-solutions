package io.github.xplore.leetcode.p0538;

import java.util.*;
import java.math.*;

public class Solution {
 public TreeNode convertBST(TreeNode root) {
  TreeNode current=root;int sum=0;
  while(current!=null){
   if(current.right==null){
    sum+=current.val;current.val=sum;current=current.left;
   }else{
    TreeNode next=current.right;
    while(next.left!=null && next.left!=current)next=next.left;
    if(next.left==null){next.left=current;current=current.right;}
    else{
     next.left=null;sum+=current.val;current.val=sum;current=current.left;
    }
   }
  }
  return root;
 }
}
