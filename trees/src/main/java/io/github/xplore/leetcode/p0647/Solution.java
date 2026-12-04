package io.github.xplore.leetcode.p0647;

import java.util.*;
import java.math.*;

public class Solution {
 public int countSubstrings(String s) {
  int n=s.length(),total=0,left=0,right=-1;
  int[] radius=new int[n];
  for(int i=0;i<n;i++){
   int length=i>right?1:Math.min(radius[left+right-i],right-i+1);
   while(i-length>=0 && i+length<n && s.charAt(i-length)==s.charAt(i+length))length++;
   radius[i]=length;total+=length;
   if(i+length-1>right){left=i-length+1;right=i+length-1;}
  }
  left=0;right=-1;
  for(int i=0;i<n;i++){
   int length=i>right?0:Math.min(radius[left+right-i+1],right-i+1);
   while(i-length-1>=0 && i+length<n && s.charAt(i-length-1)==s.charAt(i+length))length++;
   radius[i]=length;total+=length;
   if(i+length-1>right){left=i-length;right=i+length-1;}
  }
  return total;
 }
}
