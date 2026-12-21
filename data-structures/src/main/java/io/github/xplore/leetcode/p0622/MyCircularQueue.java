package io.github.xplore.leetcode.p0622;

import java.util.*;
import java.math.*;

// Approach: fixed-size array with a head index and a size; positions wrap around with modulo.
// Time: O(1) per operation, Space: O(k).
public class MyCircularQueue {
 private final int[] data;
 private int head,size;
 public MyCircularQueue(int capacity){data=new int[capacity];}
 public boolean enQueue(int value){
  if(isFull())return false;
  // Rear slot = (head + size) mod capacity.
  data[(head+size)%data.length]=value;size++;return true;
 }
 public boolean deQueue(){
  if(isEmpty())return false;
  head=(head+1)%data.length;size--;return true;
 }
 public int Front(){return isEmpty()?-1:data[head];}
 public int Rear(){return isEmpty()?-1:data[(head+size-1)%data.length];}
 public boolean isEmpty(){return size==0;}
 public boolean isFull(){return size==data.length;}
}
