package io.github.xplore.leetcode.p0423;

import java.util.*;
import java.math.*;

// Approach: identify digits by letters unique to their spelling: z->0, w->2, u->4, x->6, g->8 first,
// then h->3, f->5, s->7, o->1, i->9 after subtracting already counted digits.
// Time: O(n), Space: O(1).
public class Solution {
 public String originalDigits(String text) {
  int[] letters=new int[26],digits=new int[10];
  for(int charIndex=0;charIndex<text.length();charIndex++)letters[text.charAt(charIndex)-'a']++;
  // Digits with a unique letter: zero (z), two (w), four (u), six (x), eight (g).
  digits[0]=letters['z'-'a'];digits[2]=letters['w'-'a'];
  digits[4]=letters['u'-'a'];digits[6]=letters['x'-'a'];
  digits[8]=letters['g'-'a'];
  // Remaining digits by subtracting the counted ones.
  digits[3]=letters['h'-'a']-digits[8];
  digits[5]=letters['f'-'a']-digits[4];
  digits[7]=letters['s'-'a']-digits[6];
  digits[1]=letters['o'-'a']-digits[0]-digits[2]-digits[4];
  digits[9]=letters['i'-'a']-digits[5]-digits[6]-digits[8];
  int length=0;for(int count:digits)length+=count;
  char[] result=new char[length];int index=0;
  for(int direction=0;direction<10;direction++)for(int columnIndex=0;columnIndex<digits[direction];columnIndex++)result[index++]=(char)('0'+direction);
  return new String(result);
 }
}
