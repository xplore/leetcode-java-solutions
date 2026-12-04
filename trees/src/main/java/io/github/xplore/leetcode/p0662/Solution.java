package io.github.xplore.leetcode.p0662;

import java.util.*;
import java.math.*;

public class Solution {
 private static class Entry {
  TreeNode node;long position;
  Entry(TreeNode node,long position){this.node=node;this.position=position;}
 }
 public int widthOfBinaryTree(TreeNode root) {
  Deque<Entry> queue=new ArrayDeque<>();queue.offer(new Entry(root,0));
  long best=1;
  while(!queue.isEmpty()){
   int size=queue.size();long base=queue.peek().position,last=0;
   for(int i=0;i<size;i++){
    Entry entry=queue.poll();last=entry.position-base;
    if(entry.node.left!=null)queue.offer(new Entry(entry.node.left,2*last));
    if(entry.node.right!=null)queue.offer(new Entry(entry.node.right,2*last+1));
   }
   best=Math.max(best,last+1);
  }
  return (int)best;
 }
}
