package io.github.xplore.leetcode.p0547;

import java.util.*;
import java.math.*;

// Approach: union-find with union by size and path compression; the number of components is the number of provinces.
// Time: O(n^2 alpha(n)), Space: O(n).
public class Solution {
 public int findCircleNum(int[][] isConnected) {
  int rowCount=isConnected.length,count=rowCount;
  // parent[x] < 0 means x is a root (negative size).
  int[] parent=new int[rowCount];Arrays.fill(parent,-1);
  for(int rowIndex=0;rowIndex<rowCount;rowIndex++)for(int innerIndex=rowIndex+1;innerIndex<rowCount;innerIndex++){
   if(isConnected[rowIndex][innerIndex]==0)continue;
   int first=find(parent,rowIndex),second=find(parent,innerIndex);
   if(first==second)continue;
   // Union by size: attach the smaller tree under the larger one.
   if(parent[first]>parent[second]){int temp=first;first=second;second=temp;}
   parent[first]+=parent[second];parent[second]=first;count--;
   // Everything is connected already.
   if(count==1)return 1;
  }
  return count;
 }
 private int find(int[] parent,int city){
  int root=city;
  while(parent[root]>=0)root=parent[root];
  while(city!=root){int next=parent[city];parent[city]=root;city=next;}
  return root;
 }
}
