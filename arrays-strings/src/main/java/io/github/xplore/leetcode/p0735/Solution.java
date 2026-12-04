package io.github.xplore.leetcode.p0735;

import java.util.*;
import java.math.*;

public class Solution {
 public int[] asteroidCollision(int[] asteroids) {
  int size=0;
  for(int asteroid:asteroids){
   boolean alive=true;
   while(alive && asteroid<0 && size>0 && asteroids[size-1]>0){
    int sum=asteroids[size-1]+asteroid;
    if(sum<=0)size--;
    if(sum>=0)alive=false;
   }
   if(alive)asteroids[size++]=asteroid;
  }
  return Arrays.copyOf(asteroids,size);
 }
}
