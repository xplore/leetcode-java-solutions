package io.github.xplore.leetcode.p0386;

import java.util.*;
import java.math.*;

// Approach: generate numbers in lexicographic order iteratively: go deeper (x10) when possible, otherwise move to the next sibling,
// backtracking up when the last digit is 9 or the number reaches n.
// Time: O(n), Space: O(1) extra.
public class Solution {
 public List<Integer> lexicalOrder(int maxNumber) {
  List<Integer> result=new ArrayList<>(maxNumber);
  int current=1;
  for(int index=0;index<maxNumber;index++){
   result.add(current);
   // Go one level deeper.
   if(current<=maxNumber/10)current*=10;
   else{
    // Climb up until we can move to the next sibling.
    while(current%10==9 || current>=maxNumber)current/=10;
    current++;
   }
  }
  return result;
 }
}
