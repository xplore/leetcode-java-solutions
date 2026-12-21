package io.github.xplore.leetcode.p0508;

import java.util.*;
import java.math.*;

// Approach: post-order traversal computing each subtree sum; count frequencies and track the highest.
// Time: O(n), Space: O(n).
public class Solution {
 private int highest;
 public int[] findFrequentTreeSum(TreeNode root) {
  highest=0;Map<Integer,Integer> counts=new HashMap<>();
  sum(root,counts);
  int size=0;for(int count:counts.values())if(count==highest)size++;
  int[] answer=new int[size];int index=0;
  for(Map.Entry<Integer,Integer> entry:counts.entrySet())
   if(entry.getValue()==highest)answer[index++]=entry.getKey();
  return answer;
 }
 private int sum(TreeNode node,Map<Integer,Integer> counts){
  if(node==null)return 0;
  // Sum of this subtree; update its frequency.
  int total=node.val+sum(node.left,counts)+sum(node.right,counts);
  int count=counts.getOrDefault(total,0)+1;counts.put(total,count);
  highest=Math.max(highest,count);return total;
 }
}
