package io.github.xplore.leetcode.p0678;

import java.util.*;
import java.math.*;

public class Solution {
 public boolean checkValidString(String s) {
  int minimum=0,maximum=0;
  for(int i=0;i<s.length();i++){
   char c=s.charAt(i);
   if(c=='('){minimum++;maximum++;}
   else if(c==')'){minimum--;maximum--;}
   else{minimum--;maximum++;}
   if(maximum<0)return false;
   minimum=Math.max(0,minimum);
  }
  return minimum==0;
 }
}
