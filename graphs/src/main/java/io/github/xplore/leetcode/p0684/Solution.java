package io.github.xplore.leetcode.p0684;

import java.util.*;
import java.math.*;

// Approach: union-find; the first edge joining two nodes already connected closes a cycle and is the answer.
// Time: O(n alpha(n)), Space: O(n).
public class Solution {
 public int[] findRedundantConnection(int[][] edges) {
  int[] parent=new int[edges.length+1];Arrays.fill(parent,-1);
  for(int[] edge:edges){
   int first=find(parent,edge[0]),second=find(parent,edge[1]);
   if(first==second)return edge;
   // Union by size.
   if(parent[first]>parent[second]){int temp=first;first=second;second=temp;}
   parent[first]+=parent[second];parent[second]=first;
  }
  return new int[0];
 }
 // Find with path compression.
 private int find(int[] parent,int node){
  int root=node;
  while(parent[root]>=0)root=parent[root];
  while(node!=root){int next=parent[node];parent[node]=root;node=next;}
  return root;
 }
}
