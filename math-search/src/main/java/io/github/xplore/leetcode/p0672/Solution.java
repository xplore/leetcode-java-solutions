package io.github.xplore.leetcode.p0672;

import java.util.*;
import java.math.*;

public class Solution {
 public int flipLights(int n,int presses) {
  n=Math.min(n,6);long states=0;
  for(int buttons=0;buttons<16;buttons++){
   int count=Integer.bitCount(buttons);
   if(count>presses || ((presses-count)&1)!=0)continue;
   int state=0;
   for(int bulb=1;bulb<=n;bulb++){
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
