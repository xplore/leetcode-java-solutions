package io.github.xplore.leetcode.p0654;

import java.util.*;
import java.math.*;

// Approach: monotonic decreasing stack. Smaller values popped become the left child of the new node; the new node becomes the right child of the one below.
// Time: O(n), Space: O(n).
public class Solution {
 public TreeNode constructMaximumBinaryTree(int[] nums) {
  TreeNode[] stack=new TreeNode[nums.length];int size=0;
  for(int value:nums){
   TreeNode node=new TreeNode(value);
   // Pop smaller values: the last popped is the new node's left subtree.
   while(size>0 && stack[size-1].val<value)node.left=stack[--size];
   // The new node is the right child of the previous greater value.
   if(size>0)stack[size-1].right=node;
   stack[size++]=node;
  }
  return stack[0];
 }
}
