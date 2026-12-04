package io.github.xplore.leetcode.p0394;

import java.util.*;
import java.math.*;

public class Solution {
 public String decodeString(String s) {
  int[] starts=new int[s.length()],repeats=new int[s.length()];
  int depth=0,number=0;
  StringBuilder output=new StringBuilder();
  for(int i=0;i<s.length();i++){
   char c=s.charAt(i);
   if(c>='0' && c<='9')number=number*10+c-'0';
   else if(c=='['){starts[depth]=output.length();repeats[depth++]=number;number=0;}
   else if(c==']'){
    int start=starts[--depth],length=output.length()-start,count=repeats[depth];
    output.ensureCapacity(output.length()+length*(count-1));
    for(int r=1;r<count;r++)for(int j=0;j<length;j++)output.append(output.charAt(start+j));
   }else output.append(c);
  }
  return output.toString();
 }
}
