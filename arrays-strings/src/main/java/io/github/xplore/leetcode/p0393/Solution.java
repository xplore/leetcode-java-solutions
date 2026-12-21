package io.github.xplore.leetcode.p0393;

import java.util.*;
import java.math.*;

// Approach: scan the bytes; a leading byte tells how many continuation bytes (10xxxxxx) must follow.
// Time: O(n), Space: O(1).
public class Solution {
 public boolean validUtf8(int[] data) {
  int remaining=0;
  for(int second:data){
   // Expecting a continuation byte: it must look like 10xxxxxx.
   if(remaining>0){
    if((second&192)!=128)return false;
    remaining--;
   // Single-byte character (0xxxxxxx).
   }else if((second&128)==0)continue;
   // Leading bytes for 2, 3 and 4 byte characters.
   else if((second&224)==192)remaining=1;
   else if((second&240)==224)remaining=2;
   else if((second&248)==240)remaining=3;
   else return false;
  }
  return remaining==0;
 }
}
