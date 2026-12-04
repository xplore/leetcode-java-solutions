package io.github.xplore.leetcode.p0564;

import java.util.*;
import java.math.*;

public class Solution{long mk(long p,int L){String s=Long.toString(p);StringBuilder sb=new StringBuilder(s);int e=(L%2==1)?s.length()-1:s.length();for(int i=e-1;i>=0;i--)sb.append(s.charAt(i));return sb.length()>18?-1:Long.parseLong(sb.toString());}public String nearestPalindromic(String n){int L=n.length();long v=Long.parseLong(n);long a=1;for(int i=0;i<L;i++)a*=10;long b=a/10;long[] cs=new long[5];cs[0]=a+1;cs[1]=b-1;long pre=Long.parseLong(n.substring(0,(L+1)/2));for(int d=-1;d<=1;d++)cs[2+d+1]=mk(pre+d,L);long best=-1,bd=Long.MAX_VALUE;for(long x:cs){if(x==v||x<0)continue;long d=x>v?x-v:v-x;if(d<bd||(d==bd&&x<best)){bd=d;best=x;}}return Long.toString(best);}}
