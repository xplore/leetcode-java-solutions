package io.github.xplore.leetcode.p0672;

import java.util.*;
import java.math.*;

// Approach: enumerate all 16 combinations of the four buttons used an odd/even number of times (only parity matters); keep those matching the presses count and collect distinct states.
// Time: O(16 * n), Space: O(1).
public class Solution {
 public int flipLights(int bulbs,int presses) {
  bulbs=Math.min(bulbs,6);long states=0;
  for(int buttons=0;buttons<16;buttons++){
   // Number of distinct buttons used must not exceed presses and must match its parity.
   int count=Integer.bitCount(buttons);
   if(count>presses || ((presses-count)&1)!=0)continue;
   int state=0;
   // Compute the final on/off pattern for the first 6 bulbs.
   for(int bulb=1;bulb<=bulbs;bulb++){
    int flipped=buttons&1;
    if(bulb%2==0)flipped^=(buttons>>>1)&1;
    else flipped^=(buttons>>>2)&1;
    if(bulb%3==1)flipped^=(buttons>>>3)&1;
    state|=flipped<<(bulb-1);
   }
   states|=1L<<state;
  }
  return Long.bitCount(states);
 }
}
