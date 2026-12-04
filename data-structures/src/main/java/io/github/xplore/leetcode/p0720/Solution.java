package io.github.xplore.leetcode.p0720;

import java.util.*;
import java.math.*;

public class Solution {
 public String longestWord(String[] words) {
  Arrays.sort(words);
  Set<String> buildable=new HashSet<>();buildable.add("");
  String best="";
  for(String word:words)
   if(buildable.contains(word.substring(0,word.length()-1))){
    buildable.add(word);
    if(word.length()>best.length())best=word;
   }
  return best;
 }
}
