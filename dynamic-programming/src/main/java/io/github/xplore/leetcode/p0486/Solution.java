package io.github.xplore.leetcode.p0486;

import java.util.*;
import java.math.*;

// Approach: DP on the score difference. memo holds the best difference a player can get on a subarray, updated in place by interval length.
// Player 1 wins if the difference is >= 0. An even number of elements always lets player 1 win.
// Time: O(n^2), Space: O(n).
public class Solution {
 public boolean predictTheWinner(int[] nums) {
  int numsLength=nums.length;
  // With an even count, player 1 can always take all even or all odd positions: a guaranteed win.
  if((numsLength&1)==0)return true;
  int[] memo=nums.clone();
  for(int left=numsLength-2;left>=0;left--)
   for(int right=left+1;right<numsLength;right++)
    // Take the left or right end; subtract the opponent's best result on the rest.
    memo[right]=Math.max(nums[left]-memo[right],nums[right]-memo[right-1]);
  return memo[numsLength-1]>=0;
 }
}
