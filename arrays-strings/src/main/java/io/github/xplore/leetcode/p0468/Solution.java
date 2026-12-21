package io.github.xplore.leetcode.p0468;

import java.util.*;
import java.math.*;

// Approach: split on the separator manually and validate each group: IPv4 groups are 1-3 digits, no leading zero, value <= 255;
// IPv6 groups are 1-4 hex digits. Exactly 4 or 8 groups are required.
// Time: O(n), Space: O(1).
public class Solution {
 public String validIPAddress(String queryIP) {
  boolean ipv4=queryIP.indexOf('.')>=0;
  char separator=ipv4?'.':':';
  int groups=0,start=0,queryIPLength=queryIP.length();
  for(int queryIPIndex=0;queryIPIndex<=queryIPLength;queryIPIndex++){
   // Process a group when the separator or the end is reached.
   if(queryIPIndex<queryIPLength && queryIP.charAt(queryIPIndex)!=separator)continue;
   int length=queryIPIndex-start;
   // Length limits per group.
   if(length==0 || length>(ipv4?3:4))return "Neither";
   // No leading zeros in IPv4 groups.
   if(ipv4 && length>1 && queryIP.charAt(start)=='0')return "Neither";
   int value=0;
   for(int innerIndex=start;innerIndex<queryIPIndex;innerIndex++){
    char character=queryIP.charAt(innerIndex);
    if(character>='0' && character<='9')value=value*10+character-'0';
    // Hex letters are allowed in IPv6 only.
    else if(!ipv4 && ((character>='a' && character<='f') || (character>='A' && character<='F')))continue;
    else return "Neither";
   }
   if(ipv4 && value>255)return "Neither";
   groups++;start=queryIPIndex+1;
  }
  return groups==(ipv4?4:8)?(ipv4?"IPv4":"IPv6"):"Neither";
 }
}
