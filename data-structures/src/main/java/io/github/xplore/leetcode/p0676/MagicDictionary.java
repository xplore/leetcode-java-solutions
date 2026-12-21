package io.github.xplore.leetcode.p0676;

import java.util.*;
import java.math.*;

// Approach: bucket words by length; a search word matches if exactly one character differs from a same-length word.
// Time: O(total words * L) per search, Space: O(total characters).
public class MagicDictionary {
 private final Map<Integer,List<String>> words=new HashMap<>();
 public MagicDictionary() {}
 public void buildDict(String[] dictionary){
  words.clear();
  for(String word:dictionary)words.computeIfAbsent(word.length(),key->new ArrayList<>()).add(word);
 }
 public boolean search(String searchWord){
  List<String> candidates=words.get(searchWord.length());
  if(candidates==null)return false;
  for(String candidate:candidates){
   int differences=0;
   // Count differing characters (stop after 2).
   for(int index=0;index<searchWord.length() && differences<=1;index++)
    if(candidate.charAt(index)!=searchWord.charAt(index))differences++;
   if(differences==1)return true;
  }
  return false;
 }
}
