package io.github.xplore.leetcode.p0547;

import java.util.*;
import java.math.*;

public class Solution {
 public int findCircleNum(int[][] isConnected) {
  int n=isConnected.length,count=n;
  int[] parent=new int[n];Arrays.fill(parent,-1);
  for(int i=0;i<n;i++)for(int j=i+1;j<n;j++){
   if(isConnected[i][j]==0)continue;
   int a=find(parent,i),b=find(parent,j);
   if(a==b)continue;
   if(parent[a]>parent[b]){int temp=a;a=b;b=temp;}
   parent[a]+=parent[b];parent[b]=a;count--;
   if(count==1)return 1;
  }
  return count;
 }
 private int find(int[] parent,int x){
  int root=x;
  while(parent[root]>=0)root=parent[root];
  while(x!=root){int next=parent[x];parent[x]=root;x=next;}
  return root;
 }
}
