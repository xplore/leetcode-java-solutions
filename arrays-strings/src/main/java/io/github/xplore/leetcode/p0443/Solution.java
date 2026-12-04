package io.github.xplore.leetcode.p0443;

import java.util.*;
import java.math.*;

public class Solution {
 public int compress(char[] chars) {
  int read=0,write=0;
  while(read<chars.length){
   char c=chars[read];int start=read;
   while(read<chars.length && chars[read]==c)read++;
   chars[write++]=c;int count=read-start;
   if(count>1){
    int digitStart=write;
    while(count>0){chars[write++]=(char)('0'+count%10);count/=10;}
    for(int l=digitStart,r=write-1;l<r;l++,r--){
     char temp=chars[l];chars[l]=chars[r];chars[r]=temp;
    }
   }
  }
  return write;
 }
}
