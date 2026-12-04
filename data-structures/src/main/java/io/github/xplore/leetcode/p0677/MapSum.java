package io.github.xplore.leetcode.p0677;

import java.util.*;
import java.math.*;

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
  if(index==key.length()){delta=value-node.value;node.value=value;}
  else{
   char c=key.charAt(index);Node child=node.child;
   while(child!=null && child.letter!=c)child=child.sibling;
   if(child==null){child=new Node(c);child.sibling=node.child;node.child=child;}
   delta=update(child,key,index+1,value);
  }
  node.total+=delta;return delta;
 }
 public int sum(String prefix){
  Node node=root;
  for(int i=0;i<prefix.length();i++){
   node=node.child;
   while(node!=null && node.letter!=prefix.charAt(i))node=node.sibling;
   if(node==null)return 0;
  }
  return node.total;
 }
}
