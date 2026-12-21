package io.github.xplore.leetcode.p0735;

import java.util.*;
import java.math.*;

// Approach: stack simulated in place on the input array. A negative asteroid destroys smaller positive ones on top; equal sizes destroy each other.
// Time: O(n), Space: O(1) extra.
public class Solution {
 public int[] asteroidCollision(int[] asteroids) {
  int size=0;
  for(int asteroid:asteroids){
   boolean alive=true;
   // A left-moving asteroid collides with the right-moving one on top.
   while(alive && asteroid<0 && size>0 && asteroids[size-1]>0){
    int sum=asteroids[size-1]+asteroid;
    // The top asteroid is destroyed (smaller or equal).
    if(sum<=0)size--;
    // The incoming asteroid is destroyed (not larger).
    if(sum>=0)alive=false;
   }
   if(alive)asteroids[size++]=asteroid;
  }
  return Arrays.copyOf(asteroids,size);
 }
}
