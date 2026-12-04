package io.github.xplore.leetcode.p0636;

import java.util.*;
import java.math.*;

public class Solution {
 public int[] exclusiveTime(int n,List<String> logs) {
  int[] result=new int[n],stack=new int[logs.size()/2];
  int size=0,previous=0;
  for(String log:logs){
   int index=0,id=0,time=0;
   while(log.charAt(index)!=':')id=id*10+log.charAt(index++)-'0';
   boolean start=log.charAt(index+1)=='s';
   index=log.indexOf(':',index+1)+1;
   while(index<log.length())time=time*10+log.charAt(index++)-'0';
   if(start){
    if(size>0)result[stack[size-1]]+=time-previous;
    stack[size++]=id;previous=time;
   }else{
    result[stack[--size]]+=time-previous+1;previous=time+1;
   }
  }
  return result;
 }
}
