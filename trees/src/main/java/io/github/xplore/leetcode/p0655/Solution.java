package io.github.xplore.leetcode.p0655;

import java.util.*;
import java.math.*;

// Approach: compute the tree height; the grid is height rows by 2^height - 1 columns. Place each node in the middle of its column range, recursing into halves.
// Time: O(h * 2^h), Space: O(h * 2^h).
public class Solution {
 public List<List<String>> printTree(TreeNode root) {
  int rows=height(root),columns=(1<<rows)-1;
  List<List<String>> result=new ArrayList<>(rows);
  for(int rightIndex=0;rightIndex<rows;rightIndex++)result.add(new ArrayList<>(Collections.nCopies(columns,"")));
  fill(root,0,0,columns-1,result);return result;
 }
 private int height(TreeNode node){return node==null?0:1+Math.max(height(node.left),height(node.right));}
 private void fill(TreeNode node,int row,int left,int right,List<List<String>> result){
  if(node==null)return;
  // Middle of the column range holds this node.
  int mid=(left+right)>>>1;
  result.get(row).set(mid,Integer.toString(node.val));
  fill(node.left,row+1,left,mid-1,result);
  fill(node.right,row+1,mid+1,right,result);
 }
}
