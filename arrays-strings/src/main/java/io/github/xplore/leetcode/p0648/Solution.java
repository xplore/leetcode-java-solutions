package io.github.xplore.leetcode.p0648;

import java.util.*;
import java.math.*;

public class Solution {
 private static class Node {
  char letter;boolean terminal;Node child,sibling;
  Node(char letter){this.letter=letter;}
 }
 public String replaceWords(List<String> dictionary,String sentence) {
  Node root=new Node(' ');
  for(String word:dictionary){
   Node node=root;
   for(int i=0;i<word.length() && !node.terminal;i++){
    char c=word.charAt(i);Node child=node.child;
    while(child!=null && child.letter!=c)child=child.sibling;
    if(child==null){child=new Node(c);child.sibling=node.child;node.child=child;}
    node=child;
   }
   node.terminal=true;node.child=null;
  }
  StringBuilder result=new StringBuilder(sentence.length());
  int start=0;
  while(start<sentence.length()){
   int end=sentence.indexOf(' ',start);if(end<0)end=sentence.length();
   Node node=root;int cut=end;
   for(int i=start;i<end;i++){
    Node child=node.child;char c=sentence.charAt(i);
    while(child!=null && child.letter!=c)child=child.sibling;
    if(child==null)break;
    node=child;
    if(node.terminal){cut=i+1;break;}
   }
   if(start>0)result.append(' ');
   result.append(sentence,start,cut);start=end+1;
  }
  return result.toString();
 }
}
