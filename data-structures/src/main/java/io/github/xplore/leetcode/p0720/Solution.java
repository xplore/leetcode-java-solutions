package io.github.xplore.leetcode.p0720;

import java.util.*;
import java.math.*;

// Approach: sort the words; a word is buildable if its prefix without the last letter is buildable. Keep the longest (earliest alphabetically).
// Time: O(n log n * L), Space: O(n * L).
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
