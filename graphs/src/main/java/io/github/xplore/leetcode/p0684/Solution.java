package io.github.xplore.leetcode.p0684;

import java.util.*;
import java.math.*;

public class Solution {
 public int[] findRedundantConnection(int[][] edges) {
  int[] parent=new int[edges.length+1];Arrays.fill(parent,-1);
  for(int[] edge:edges){
   int a=find(parent,edge[0]),b=find(parent,edge[1]);
   if(a==b)return edge;
   if(parent[a]>parent[b]){int temp=a;a=b;b=temp;}
   parent[a]+=parent[b];parent[b]=a;
  }
  return new int[0];
 }
 private int find(int[] parent,int x){
  int root=x;
  while(parent[root]>=0)root=parent[root];
  while(x!=root){int next=parent[x];parent[x]=root;x=next;}
  return root;
 }
}
