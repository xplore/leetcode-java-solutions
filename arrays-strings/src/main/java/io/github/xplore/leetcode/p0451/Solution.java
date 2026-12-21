package io.github.xplore.leetcode.p0451;

import java.util.*;
import java.math.*;

// Approach: pack character and frequency into one int (frequency * 128 + character), sort the ints and write characters from highest frequency down.
// Time: O(n + 128 log 128), Space: O(n).
public class Solution {
 public String frequencySort(String text) {
  int[] frequencies=new int[128];
  for(int character=0;character<128;character++)frequencies[character]=character;
  // Add 128 per occurrence (frequency in the high bits).
  for(int charIndex=0;charIndex<text.length();charIndex++)frequencies[text.charAt(charIndex)]+=128;
  Arrays.sort(frequencies);
  char[] result=new char[text.length()];int position=0;
  // Highest entries first: write each character 'count' times.
  for(int index=127;index>=0;index--){
   int entry=frequencies[index],count=entry>>>7;
   Arrays.fill(result,position,position+count,(char)(entry&127));
   position+=count;
  }
  return new String(result);
 }
}
