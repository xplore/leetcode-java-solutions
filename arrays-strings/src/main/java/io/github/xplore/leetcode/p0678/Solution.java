package io.github.xplore.leetcode.p0678;

import java.util.*;
import java.math.*;

// Approach: greedy range of possible open-bracket counts. '*' can be '(' , ')' or empty, so the count lies in [minimum, maximum].
// Invalid if the maximum ever drops below zero; valid if zero is reachable at the end.
// Time: O(n), Space: O(1).
public class Solution {
 public boolean checkValidString(String text) {
  int minimum=0,maximum=0;
  for(int charIndex=0;charIndex<text.length();charIndex++){
   char character=text.charAt(charIndex);
   // '(' raises both bounds.
   if(character=='('){minimum++;maximum++;}
   // ')' lowers both bounds.
   else if(character==')'){minimum--;maximum--;}
   // '*' may be ')' (lower), '(' (higher) or empty.
   else{minimum--;maximum++;}
   // Even the best case has too many ')'.
   if(maximum<0)return false;
   // The count of open brackets cannot be negative.
   minimum=Math.max(0,minimum);
  }
  return minimum==0;
 }
}
