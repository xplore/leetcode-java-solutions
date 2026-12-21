package io.github.xplore.leetcode.p0394;

import java.util.*;
import java.math.*;

// Approach: one pass with stacks (arrays) of output start positions and repeat counts for each open bracket.
// On ']' the substring written since the matching '[' is repeated count-1 more times.
// Time: O(output length), Space: O(n).
public class Solution {
 public String decodeString(String text) {
  int[] starts=new int[text.length()],repeats=new int[text.length()];
  int depth=0,number=0;
  StringBuilder output=new StringBuilder();
  for(int charIndex=0;charIndex<text.length();charIndex++){
   char character=text.charAt(charIndex);
   if(character>='0' && character<='9')number=number*10+character-'0';
   // '[': remember where this group starts and how many times to repeat it.
   else if(character=='['){starts[depth]=output.length();repeats[depth++]=number;number=0;}
   else if(character==']'){
    // ']': repeat the group's text in place.
    int start=starts[--depth],length=output.length()-start,count=repeats[depth];
    output.ensureCapacity(output.length()+length*(count-1));
    for(int rightIndex=1;rightIndex<count;rightIndex++)for(int innerIndex=0;innerIndex<length;innerIndex++)output.append(output.charAt(start+innerIndex));
   }else output.append(character);
  }
  return output.toString();
 }
}
