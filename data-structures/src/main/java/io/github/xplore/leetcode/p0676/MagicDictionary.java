package io.github.xplore.leetcode.p0676;

import java.util.*;
import java.math.*;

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
   for(int i=0;i<searchWord.length() && differences<=1;i++)
    if(candidate.charAt(i)!=searchWord.charAt(i))differences++;
   if(differences==1)return true;
  }
  return false;
 }
}
