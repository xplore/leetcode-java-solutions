package io.github.xplore.leetcode.p0677;

import java.util.*;
import java.math.*;

// Approach: trie where each node stores the sum of values beneath it; inserting updates totals along the path using the difference from the old value.
// Time: O(L) per operation, Space: O(total characters).
public class MapSum {
 private static class Node {
  char letter;int value,total;Node child,sibling;
  Node(char letter){this.letter=letter;}
 }
 private final Node root=new Node(' ');
 public MapSum() {}
 public void insert(String key,int val){update(root,key,0,val);}
 private int update(Node node,String key,int index,int value){
  int delta;
  // End of key: change in value compared to the previous value of this key.
  if(index==key.length()){delta=value-node.value;node.value=value;}
  else{
   char character=key.charAt(index);Node child=node.child;
   while(child!=null && child.letter!=character)child=child.sibling;
   if(child==null){child=new Node(character);child.sibling=node.child;node.child=child;}
   delta=update(child,key,index+1,value);
  }
  // Update the subtree total on the way back.
  node.total+=delta;return delta;
 }
 public int sum(String prefix){
  Node node=root;
  for(int charIndex=0;charIndex<prefix.length();charIndex++){
   node=node.child;
   while(node!=null && node.letter!=prefix.charAt(charIndex))node=node.sibling;
   if(node==null)return 0;
  }
  return node.total;
 }
}
