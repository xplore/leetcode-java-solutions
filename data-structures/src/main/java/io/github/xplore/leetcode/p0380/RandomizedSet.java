package io.github.xplore.leetcode.p0380;

import java.util.*;
import java.math.*;

// Approach: array of values plus a hash map from value to index. Removal swaps the removed value with the last one so every operation is O(1).
// The array also shrinks when it becomes mostly empty.
// Time: O(1) average, Space: O(n).
public class RandomizedSet {
 private final Map<Integer,Integer> positions=new HashMap<>();
 private int[] values=new int[4];
 private int size;
 private final java.util.Random random=new java.util.Random();
 public RandomizedSet() {}
 public boolean insert(int val){
  if(positions.containsKey(val))return false;
  // Double the array when full.
  if(size==values.length)values=Arrays.copyOf(values,size*2);
  positions.put(val,size);values[size++]=val;return true;
 }
 public boolean remove(int val){
  Integer index=positions.remove(val);
  if(index==null)return false;
  // Move the last element into the removed slot.
  int last=values[--size];
  if(index!=size){values[index]=last;positions.put(last,index);}
  // Shrink when only a quarter is used.
  if(values.length>4 && size<=values.length/4)values=Arrays.copyOf(values,values.length/2);
  return true;
 }
 public int getRandom(){return values[random.nextInt(size)];}
}
