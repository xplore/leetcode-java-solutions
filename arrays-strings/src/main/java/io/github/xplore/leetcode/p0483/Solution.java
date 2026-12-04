package io.github.xplore.leetcode.p0483;

import java.util.*;
import java.math.*;

import java.util.*;class Solution{public String smallestGoodBase(String n){long N=Long.parseLong(n);for(int m=62;m>=2;m--){long lo=2,hi=(long)Math.pow(N,1.0/m)+1;while(lo<=hi){long k=(lo+hi)>>>1;long s=1,p=1;boolean over=false;for(int i=0;i<m;i++){if(p>N/k){over=true;break;}p*=k;s+=p;if(s>N){over=true;break;}}if(over)hi=k-1;else if(s==N)return Long.toString(k);else lo=k+1;}}return Long.toString(N-1);}}
