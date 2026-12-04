package io.github.xplore.leetcode.p0468;

import java.util.*;
import java.math.*;

public class Solution {
 public String validIPAddress(String queryIP) {
  boolean ipv4=queryIP.indexOf('.')>=0;
  char separator=ipv4?'.':':';
  int groups=0,start=0,n=queryIP.length();
  for(int i=0;i<=n;i++){
   if(i<n && queryIP.charAt(i)!=separator)continue;
   int length=i-start;
   if(length==0 || length>(ipv4?3:4))return "Neither";
   if(ipv4 && length>1 && queryIP.charAt(start)=='0')return "Neither";
   int value=0;
   for(int j=start;j<i;j++){
    char c=queryIP.charAt(j);
    if(c>='0' && c<='9')value=value*10+c-'0';
    else if(!ipv4 && ((c>='a' && c<='f') || (c>='A' && c<='F')))continue;
    else return "Neither";
   }
   if(ipv4 && value>255)return "Neither";
   groups++;start=i+1;
  }
  return groups==(ipv4?4:8)?(ipv4?"IPv4":"IPv6"):"Neither";
 }
}
