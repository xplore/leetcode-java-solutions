package io.github.xplore.leetcode.p0423;

import java.util.*;
import java.math.*;

public class Solution {
 public String originalDigits(String s) {
  int[] letters=new int[26],digits=new int[10];
  for(int i=0;i<s.length();i++)letters[s.charAt(i)-'a']++;
  digits[0]=letters['z'-'a'];digits[2]=letters['w'-'a'];
  digits[4]=letters['u'-'a'];digits[6]=letters['x'-'a'];
  digits[8]=letters['g'-'a'];
  digits[3]=letters['h'-'a']-digits[8];
  digits[5]=letters['f'-'a']-digits[4];
  digits[7]=letters['s'-'a']-digits[6];
  digits[1]=letters['o'-'a']-digits[0]-digits[2]-digits[4];
  digits[9]=letters['i'-'a']-digits[5]-digits[6]-digits[8];
  int length=0;for(int count:digits)length+=count;
  char[] result=new char[length];int index=0;
  for(int d=0;d<10;d++)for(int c=0;c<digits[d];c++)result[index++]=(char)('0'+d);
  return new String(result);
 }
}
