package io.github.xplore.leetcode.p0525;

import java.util.*;
import java.math.*;

// Approach: treat 0 as -1 and keep a running balance; the same balance at two indices means a balanced subarray between them.
// Time: O(n), Space: O(n).
public class Solution {
 public int findMaxLength(int[] nums) {
  int numsLength=nums.length,balance=numsLength,best=0;
  // first[balance] = earliest index with that balance (offset by n to be non-negative).
  int[] first=new int[2*numsLength+1];Arrays.fill(first,-2);first[numsLength]=-1;
  for(int numsIndex=0;numsIndex<numsLength;numsIndex++){
   balance+=nums[numsIndex]==1?1:-1;
   if(first[balance]==-2)first[balance]=numsIndex;
   // Seen this balance before: subarray length = distance between indices.
   else best=Math.max(best,numsIndex-first[balance]);
  }
  return best;
 }
}
