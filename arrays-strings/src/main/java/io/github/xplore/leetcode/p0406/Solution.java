package io.github.xplore.leetcode.p0406;

import java.util.*;
import java.math.*;

public class Solution {
 public int[][] reconstructQueue(int[][] people) {
  Arrays.sort(people,(a,b)->a[0]==b[0]?Integer.compare(b[1],a[1]):Integer.compare(a[0],b[0]));
  int n=people.length;int[] tree=new int[n+1];
  for(int i=1;i<=n;i++)tree[i]=i&-i;
  int[][] answer=new int[n][];
  for(int[] person:people){
   int rank=person[1]+1,index=0;
   for(int bit=Integer.highestOneBit(n);bit!=0;bit>>=1){
    int next=index+bit;
    if(next<=n && tree[next]<rank){index=next;rank-=tree[next];}
   }
   answer[index]=person;
   for(int i=index+1;i<=n;i+=i&-i)tree[i]--;
  }
  return answer;
 }
}
