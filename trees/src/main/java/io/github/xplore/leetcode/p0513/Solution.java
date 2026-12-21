package io.github.xplore.leetcode.p0513;

import java.util.*;
import java.math.*;

// Approach: BFS from the right to the left; the last node dequeued is the bottom-left value.
// Time: O(n), Space: O(n).
public class Solution {
 public int findBottomLeftValue(TreeNode root) {
  Deque<TreeNode> queue=new ArrayDeque<>();queue.offer(root);
  TreeNode node=root;
  while(!queue.isEmpty()){
   node=queue.poll();
   // Right child first, then left, so the last node visited is the leftmost on the bottom level.
   if(node.right!=null)queue.offer(node.right);
   if(node.left!=null)queue.offer(node.left);
  }
  return node.val;
 }
}
