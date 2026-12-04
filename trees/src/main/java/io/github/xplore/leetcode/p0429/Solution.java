package io.github.xplore.leetcode.p0429;

import java.util.*;
import java.math.*;

public class Solution {
 public List<List<Integer>> levelOrder(Node root) {
  List<List<Integer>> result=new ArrayList<>();
  if(root==null)return result;
  Deque<Node> queue=new ArrayDeque<>();queue.offer(root);
  while(!queue.isEmpty()){
   int size=queue.size();List<Integer> level=new ArrayList<>(size);
   for(int i=0;i<size;i++){
    Node node=queue.poll();level.add(node.val);
    if(node.children!=null)for(Node child:node.children)queue.offer(child);
   }
   result.add(level);
  }
  return result;
 }
}
