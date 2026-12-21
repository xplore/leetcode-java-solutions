package io.github.xplore.leetcode.p0652;

import java.util.*;
import java.math.*;

// Approach: serialise each subtree into a unique integer id (from its value and its children's ids); report a subtree the second time its id is seen.
// Time: O(n), Space: O(n).
public class Solution {
 public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
  List<TreeNode> result=new ArrayList<>();
  identify(root,new HashMap<>(),new int[5001],result);return result;
 }
 private int identify(TreeNode node,Map<Long,Integer> ids,int[] counts,List<TreeNode> result){
  if(node==null)return 0;
  int left=identify(node.left,ids,counts,result),right=identify(node.right,ids,counts,result);
  // Key = (value, left id, right id).
  long key=((long)(node.val+200)<<26)|((long)left<<13)|right;
  Integer identifier=ids.get(key);
  if(identifier==null){identifier=ids.size()+1;ids.put(key,identifier);}
  // Second occurrence: add it to the answer once.
  if(++counts[identifier]==2)result.add(node);
  return identifier;
 }
}
