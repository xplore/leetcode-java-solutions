package io.github.xplore.leetcode.p0662;

import java.util.*;
import java.math.*;

// Approach: BFS level by level, giving each node a position index (2p, 2p+1) relative to the leftmost node of its level; width = last - first + 1.
// Time: O(n), Space: O(n).
public class Solution {
 private static class Entry {
  TreeNode node;long position;
  Entry(TreeNode node,long position){this.node=node;this.position=position;}
 }
 public int widthOfBinaryTree(TreeNode root) {
  Deque<Entry> queue=new ArrayDeque<>();queue.offer(new Entry(root,0));
  long best=1;
  while(!queue.isEmpty()){
   // Normalise positions by the first node of the level to avoid overflow.
   int size=queue.size();long base=queue.peek().position,last=0;
   for(int index=0;index<size;index++){
    Entry entry=queue.poll();last=entry.position-base;
    if(entry.node.left!=null)queue.offer(new Entry(entry.node.left,2*last));
    if(entry.node.right!=null)queue.offer(new Entry(entry.node.right,2*last+1));
   }
   best=Math.max(best,last+1);
  }
  return (int)best;
 }
}
