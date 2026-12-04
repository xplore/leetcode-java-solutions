package io.github.xplore.leetcode.p0686;

import java.util.*;
import java.math.*;

public class Solution {
 public int repeatedStringMatch(String a,String b) {
  int n=a.length(),m=b.length();int[] prefix=new int[m];
  for(int i=1,j=0;i<m;i++){
   while(j>0 && b.charAt(i)!=b.charAt(j))j=prefix[j-1];
   if(b.charAt(i)==b.charAt(j))j++;
   prefix[i]=j;
  }
  for(int i=0,j=0;i<n+m-1;i++){
   char c=a.charAt(i%n);
   while(j>0 && c!=b.charAt(j))j=prefix[j-1];
   if(c==b.charAt(j))j++;
   if(j==m)return (i+n)/n;
  }
  return -1;
 }
}
