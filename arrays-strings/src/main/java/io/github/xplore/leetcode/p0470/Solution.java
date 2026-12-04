package io.github.xplore.leetcode.p0470;

import java.util.*;
import java.math.*;

public class Solution extends SolBase {
 public int rand10() {
  while(true){
   int value=(rand7()-1)*7+rand7();
   if(value<=40)return (value-1)%10+1;
   value=(value-41)*7+rand7();
   if(value<=60)return (value-1)%10+1;
   value=(value-61)*7+rand7();
   if(value<=20)return (value-1)%10+1;
  }
 }
}
