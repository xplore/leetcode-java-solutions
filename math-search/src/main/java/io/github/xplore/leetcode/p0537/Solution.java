package io.github.xplore.leetcode.p0537;

import java.util.*;
import java.math.*;

// Approach: parse the real and imaginary parts, then multiply: (a+bi)(c+di) = (ac - bd) + (ad + bc)i.
// Time: O(n), Space: O(1).
public class Solution {
 public String complexNumberMultiply(String num1,String num2) {
  int position=num1.indexOf('+'),query=num2.indexOf('+');
  int firstReal=parse(num1,0,position),firstImaginary=parse(num1,position+1,num1.length()-1);
  int secondReal=parse(num2,0,query),secondImaginary=parse(num2,query+1,num2.length()-1);
  return (firstReal*secondReal-firstImaginary*secondImaginary)+"+"+(firstReal*secondImaginary+firstImaginary*secondReal)+"i";
 }
 private int parse(String text,int start,int end){
  int sign=1,value=0;
  if(text.charAt(start)=='-'){sign=-1;start++;}
  while(start<end)value=value*10+text.charAt(start++)-'0';
  return sign*value;
 }
}
