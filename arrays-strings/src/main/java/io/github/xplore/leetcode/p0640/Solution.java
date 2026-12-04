package io.github.xplore.leetcode.p0640;

import java.util.*;
import java.math.*;

public class Solution {
 public String solveEquation(String equation) {
  int coefficient=0,constant=0,side=1,sign=1,i=0;
  while(i<equation.length()){
   char c=equation.charAt(i);
   if(c=='='){side=-1;sign=1;i++;continue;}
   if(c=='+' || c=='-'){sign=c=='+'?1:-1;i++;continue;}
   int value=0;boolean digits=false;
   while(i<equation.length() && equation.charAt(i)>='0' && equation.charAt(i)<='9'){
    value=value*10+equation.charAt(i++)-'0';digits=true;
   }
   if(i<equation.length() && equation.charAt(i)=='x'){
    coefficient+=side*sign*(digits?value:1);i++;
   }else constant+=side*sign*value;
  }
  if(coefficient==0)return constant==0?"Infinite solutions":"No solution";
  return "x="+(-constant/coefficient);
 }
}
