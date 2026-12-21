package io.github.xplore.leetcode.p0707;

import java.util.*;
import java.math.*;

// Approach: circular doubly linked list with a sentinel node; positions are reached from the nearer end (head or tail).
// Time: O(n) per indexed operation, O(1) at the ends, Space: O(n).
public class MyLinkedList {
 private static class Node {int value;Node next,prev;Node(int value){this.value=value;}}
 private final Node sentinel=new Node(0);
 private int size;
 public MyLinkedList(){sentinel.next=sentinel;sentinel.prev=sentinel;}
 // Walk from the head for the first half, from the tail for the second half.
 private Node at(int index){
  Node node;
  if(index<size/2){node=sentinel.next;for(int otherIndex=0;otherIndex<index;otherIndex++)node=node.next;}
  else{node=sentinel;for(int otherIndex=size;otherIndex>index;otherIndex--)node=node.prev;}
  return node;
 }
 public int get(int index){return index<0 || index>=size?-1:at(index).value;}
 public void addAtHead(int val){addBefore(sentinel.next,val);}
 public void addAtTail(int val){addBefore(sentinel,val);}
 public void addAtIndex(int index,int val){
  if(index>size)return;
  addBefore(at(Math.max(0,index)),val);
 }
 // Insert a new node before 'next'.
 private void addBefore(Node next,int value){
  Node node=new Node(value);node.prev=next.prev;node.next=next;
  next.prev.next=node;next.prev=node;size++;
 }
 public void deleteAtIndex(int index){
  if(index<0 || index>=size)return;
  Node node=at(index);node.prev.next=node.next;node.next.prev=node.prev;size--;
 }
}
