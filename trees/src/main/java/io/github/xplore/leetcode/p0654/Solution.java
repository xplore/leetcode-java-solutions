package io.github.xplore.leetcode.p0654;

import java.util.*;
import java.math.*;

public class Solution {
 public TreeNode constructMaximumBinaryTree(int[] nums) {
  TreeNode[] stack=new TreeNode[nums.length];int size=0;
  for(int value:nums){
   TreeNode node=new TreeNode(value);
   while(size>0 && stack[size-1].val<value)node.left=stack[--size];
   if(size>0)stack[size-1].right=node;
   stack[size++]=node;
  }
  return stack[0];
 }
}
