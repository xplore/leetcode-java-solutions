package io.github.xplore.leetcode.p0420;

import java.util.*;
import java.math.*;

public class Solution { public int strongPasswordChecker(String s){ int n=s.length(),rep=0,one=0,two=0; boolean lo=false,up=false,di=false; for(int i=0;i<n;i++){char c=s.charAt(i);if(c>='a'&&c<='z')lo=true;else if(c>='A'&&c<='Z')up=true;else if(c>='0'&&c<='9')di=true;} int m=(lo?0:1)+(up?0:1)+(di?0:1); for(int i=0;i<n;){int j=i;while(j<n&&s.charAt(j)==s.charAt(i))j++;int l=j-i;if(l>=3){rep+=l/3;if(l%3==0)one++;else if(l%3==1)two++;}i=j;} if(n<6)return Math.max(6-n,m); if(n<=20)return Math.max(rep,m); int del=n-20; rep-=Math.min(del,one); rep-=Math.min(Math.max(del-one,0),two*2)/2; rep-=Math.max(del-one-2*two,0)/3; return del+Math.max(m,rep); } }
