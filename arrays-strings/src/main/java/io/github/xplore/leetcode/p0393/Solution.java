package io.github.xplore.leetcode.p0393;

import java.util.*;
import java.math.*;

public class Solution {
 public boolean validUtf8(int[] data) {
  int remaining=0;
  for(int b:data){
   if(remaining>0){
    if((b&192)!=128)return false;
    remaining--;
   }else if((b&128)==0)continue;
   else if((b&224)==192)remaining=1;
   else if((b&240)==224)remaining=2;
   else if((b&248)==240)remaining=3;
   else return false;
  }
  return remaining==0;
 }
}
