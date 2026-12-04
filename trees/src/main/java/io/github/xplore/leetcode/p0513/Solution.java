package io.github.xplore.leetcode.p0513;

import java.util.*;
import java.math.*;

public class Solution {
 public int findBottomLeftValue(TreeNode root) {
  Deque<TreeNode> queue=new ArrayDeque<>();queue.offer(root);
  TreeNode node=root;
  while(!queue.isEmpty()){
   node=queue.poll();
   if(node.right!=null)queue.offer(node.right);
   if(node.left!=null)queue.offer(node.left);
  }
  return node.val;
 }
}
