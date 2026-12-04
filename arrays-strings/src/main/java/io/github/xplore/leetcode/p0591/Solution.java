package io.github.xplore.leetcode.p0591;

import java.util.*;
import java.math.*;

public class Solution{public boolean isValid(String s){int n=s.length();int[] st=new int[n/3+2];int[] en=new int[n/3+2];String op="<!"+(char)91+"CDATA"+(char)91,cl=""+(char)93+(char)93+">";int k=0;int i=0;while(i<n){if(k==0&&i>0)return false;if(s.startsWith(op,i)){if(k==0)return false;int j=s.indexOf(cl,i+9);if(j<0)return false;i=j+3;}else if(s.startsWith("</",i)){int j=s.indexOf('>',i);if(j<0||k==0)return false;int len=j-i-2;if(len!=en[k-1]-st[k-1]||!s.regionMatches(i+2,s,st[k-1],len))return false;k--;i=j+1;}else if(s.charAt(i)=='<'){int j=s.indexOf('>',i);if(j<0)return false;int len=j-i-1;if(len<1||len>9)return false;for(int x=i+1;x<j;x++){char c=s.charAt(x);if(c<'A'||c>'Z')return false;}st[k]=i+1;en[k]=j;k++;i=j+1;}else{if(k==0)return false;i++;}}return k==0&&n>0;}}
