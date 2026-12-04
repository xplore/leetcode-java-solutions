package io.github.xplore.leetcode.p0652;

import java.util.*;
import java.math.*;

public class Solution {
 public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
  List<TreeNode> result=new ArrayList<>();
  identify(root,new HashMap<>(),new int[5001],result);return result;
 }
 private int identify(TreeNode node,Map<Long,Integer> ids,int[] counts,List<TreeNode> result){
  if(node==null)return 0;
  int left=identify(node.left,ids,counts,result),right=identify(node.right,ids,counts,result);
  long key=((long)(node.val+200)<<26)|((long)left<<13)|right;
  Integer id=ids.get(key);
  if(id==null){id=ids.size()+1;ids.put(key,id);}
  if(++counts[id]==2)result.add(node);
  return id;
 }
}
