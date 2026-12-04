package io.github.xplore.leetcode.p0380;

import java.util.*;
import java.math.*;

public class RandomizedSet {
 private final Map<Integer,Integer> positions=new HashMap<>();
 private int[] values=new int[4];
 private int size;
 private final java.util.Random random=new java.util.Random();
 public RandomizedSet() {}
 public boolean insert(int val){
  if(positions.containsKey(val))return false;
  if(size==values.length)values=Arrays.copyOf(values,size*2);
  positions.put(val,size);values[size++]=val;return true;
 }
 public boolean remove(int val){
  Integer index=positions.remove(val);
  if(index==null)return false;
  int last=values[--size];
  if(index!=size){values[index]=last;positions.put(last,index);}
  if(values.length>4 && size<=values.length/4)values=Arrays.copyOf(values,values.length/2);
  return true;
 }
 public int getRandom(){return values[random.nextInt(size)];}
}
