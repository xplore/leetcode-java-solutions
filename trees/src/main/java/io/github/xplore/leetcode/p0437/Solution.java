package io.github.xplore.leetcode.p0437;

import java.util.*;
import java.math.*;

public class Solution {
 public int pathSum(TreeNode root,int targetSum) {
  Map<Long,Integer> frequencies=new HashMap<>();frequencies.put(0L,1);
  return count(root,0L,targetSum,frequencies);
 }
 private int count(TreeNode node,long sum,int target,Map<Long,Integer> frequencies){
  if(node==null)return 0;
  sum+=node.val;
  int result=frequencies.getOrDefault(sum-target,0);
  frequencies.put(sum,frequencies.getOrDefault(sum,0)+1);
  result+=count(node.left,sum,target,frequencies)+count(node.right,sum,target,frequencies);
  int remaining=frequencies.get(sum)-1;
  if(remaining==0)frequencies.remove(sum);else frequencies.put(sum,remaining);
  return result;
 }
}
