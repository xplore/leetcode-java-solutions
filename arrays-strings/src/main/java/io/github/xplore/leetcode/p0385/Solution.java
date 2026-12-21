package io.github.xplore.leetcode.p0385;

import java.util.*;
import java.math.*;

// Approach: single pass with a stack of open lists; '[' starts a new list, ']' closes it, and numbers are added to the list on top.
// Time: O(n), Space: O(depth).
public class Solution {
 public NestedInteger deserialize(String text) {
  // A plain number is a single integer.
  if(text.charAt(0)!='[')return new NestedInteger(Integer.parseInt(text));
  Deque<NestedInteger> stack=new ArrayDeque<>();
  NestedInteger root=null;
  for(int charIndex=0;charIndex<text.length();charIndex++){
   char character=text.charAt(charIndex);
   // New list: attach it to its parent (or make it the root).
   if(character=='['){
    NestedInteger list=new NestedInteger();
    if(stack.isEmpty())root=list;else stack.peek().add(list);
    stack.push(list);
   }else if(character==']')stack.pop();
   // Parse a (possibly negative) number and add it to the current list.
   else if(character!=','){
    int sign=1,value=0;
    if(character=='-'){sign=-1;charIndex++;}
    while(charIndex<text.length() && text.charAt(charIndex)>='0' && text.charAt(charIndex)<='9'){
     value=value*10+text.charAt(charIndex)-'0';charIndex++;
    }
    stack.peek().add(new NestedInteger(sign*value));charIndex--;
   }
  }
  return root;
 }
}
