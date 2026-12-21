package io.github.xplore.leetcode.p0648;

import java.util.*;
import java.math.*;

// Approach: build a trie of roots (first-child/next-sibling links, stopping at the shortest root). For each word of the sentence, follow the trie and cut at the first root found.
// Time: O(total characters), Space: O(roots).
public class Solution {
 private static class Node {
  char letter;boolean terminal;Node child,sibling;
  Node(char letter){this.letter=letter;}
 }
 public String replaceWords(List<String> dictionary,String sentence) {
  Node root=new Node(' ');
  for(String word:dictionary){
   Node node=root;
   // Insert the root, stopping early if a shorter root already ends here.
   for(int index=0;index<word.length() && !node.terminal;index++){
    char character=word.charAt(index);Node child=node.child;
    while(child!=null && child.letter!=character)child=child.sibling;
    if(child==null){child=new Node(character);child.sibling=node.child;node.child=child;}
    node=child;
   }
   // This root makes longer roots with the same prefix unnecessary.
   node.terminal=true;node.child=null;
  }
  StringBuilder result=new StringBuilder(sentence.length());
  int start=0;
  while(start<sentence.length()){
   int end=sentence.indexOf(' ',start);if(end<0)end=sentence.length();
   Node node=root;int cut=end;
   // Find the shortest root that is a prefix of the word.
   for(int index=start;index<end;index++){
    Node child=node.child;char character=sentence.charAt(index);
    while(child!=null && child.letter!=character)child=child.sibling;
    if(child==null)break;
    node=child;
    if(node.terminal){cut=index+1;break;}
   }
   if(start>0)result.append(' ');
   result.append(sentence,start,cut);start=end+1;
  }
  return result.toString();
 }
}
