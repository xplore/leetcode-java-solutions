package io.github.xplore.leetcode.p0640;

import java.util.*;
import java.math.*;

// Approach: parse the equation into a coefficient of x and a constant (moving the right side to the left with a sign flip), then solve.
// Time: O(n), Space: O(1).
public class Solution {
 public String solveEquation(String equation) {
  int coefficient=0,constant=0,side=1,sign=1,index=0;
  while(index<equation.length()){
   char character=equation.charAt(index);
   // After '=' signs are flipped.
   if(character=='='){side=-1;sign=1;index++;continue;}
   if(character=='+' || character=='-'){sign=character=='+'?1:-1;index++;continue;}
   int value=0;boolean digits=false;
   while(index<equation.length() && equation.charAt(index)>='0' && equation.charAt(index)<='9'){
    value=value*10+equation.charAt(index++)-'0';digits=true;
   }
   if(index<equation.length() && equation.charAt(index)=='x'){
    // Term with x: coefficient defaults to 1 (or -1).
    coefficient+=side*sign*(digits?value:1);index++;
   }else constant+=side*sign*value;
  }
  // 0x = c: infinite or no solutions.
  if(coefficient==0)return constant==0?"Infinite solutions":"No solution";
  return "x="+(-constant/coefficient);
 }
}
