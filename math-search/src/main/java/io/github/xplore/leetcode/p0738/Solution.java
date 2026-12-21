package io.github.xplore.leetcode.p0738;

import java.util.*;
import java.math.*;

// Approach: scan digit places from low to high; when a digit is larger than the next one, decrease the prefix by one and set the lower digits to 9.
// Time: O(log n), Space: O(1).
public class Solution {
 public int monotoneIncreasingDigits(int number) {
  for(long place=10;place<=number;place*=10)
   if((number/place)%10>(number/(place/10))%10)number=(int)((number/place)*place-1);
  return number;
 }
}
