package io.github.xplore.leetcode.p0641;

import java.util.*;
import java.math.*;

public class MyCircularDeque {
 private final int[] data;
 private int head,size;
 public MyCircularDeque(int k){data=new int[k];}
 public boolean insertFront(int value){
  if(isFull())return false;
  head=(head+data.length-1)%data.length;data[head]=value;size++;return true;
 }
 public boolean insertLast(int value){
  if(isFull())return false;
  data[(head+size)%data.length]=value;size++;return true;
 }
 public boolean deleteFront(){
  if(isEmpty())return false;
  head=(head+1)%data.length;size--;return true;
 }
 public boolean deleteLast(){if(isEmpty())return false;size--;return true;}
 public int getFront(){return isEmpty()?-1:data[head];}
 public int getRear(){return isEmpty()?-1:data[(head+size-1)%data.length];}
 public boolean isEmpty(){return size==0;}
 public boolean isFull(){return size==data.length;}
}
