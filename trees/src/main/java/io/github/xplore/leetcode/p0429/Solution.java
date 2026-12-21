package io.github.xplore.leetcode.p0429;

import java.util.*;
import java.math.*;

// Approach: BFS with a queue, one level at a time.
// Time: O(n), Space: O(n).
public class Solution {
 public List<List<Integer>> levelOrder(Node root) {
  List<List<Integer>> result=new ArrayList<>();
  if(root==null)return result;
  Deque<Node> queue=new ArrayDeque<>();queue.offer(root);
  while(!queue.isEmpty()){
   // Process exactly the nodes currently in the queue (one level).
   int size=queue.size();List<Integer> level=new ArrayList<>(size);
   for(int index=0;index<size;index++){
    Node node=queue.poll();level.add(node.val);
    if(node.children!=null)for(Node child:node.children)queue.offer(child);
   }
   result.add(level);
  }
  return result;
 }
}
