package io.github.xplore.leetcode.p0385;

import java.util.*;
import java.math.*;

public class Solution {
 public NestedInteger deserialize(String s) {
  if(s.charAt(0)!='[')return new NestedInteger(Integer.parseInt(s));
  Deque<NestedInteger> stack=new ArrayDeque<>();
  NestedInteger root=null;
  for(int i=0;i<s.length();i++){
   char c=s.charAt(i);
   if(c=='['){
    NestedInteger list=new NestedInteger();
    if(stack.isEmpty())root=list;else stack.peek().add(list);
    stack.push(list);
   }else if(c==']')stack.pop();
   else if(c!=','){
    int sign=1,value=0;
    if(c=='-'){sign=-1;i++;}
    while(i<s.length() && s.charAt(i)>='0' && s.charAt(i)<='9'){
     value=value*10+s.charAt(i)-'0';i++;
    }
    stack.peek().add(new NestedInteger(sign*value));i--;
   }
  }
  return root;
 }
}
