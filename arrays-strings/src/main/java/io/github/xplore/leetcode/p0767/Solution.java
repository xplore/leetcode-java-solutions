package io.github.xplore.leetcode.p0767;

import java.util.*;
import java.math.*;

public class Solution {
    public String reorganizeString(String s) {
        int[] count=new int[26];
        for (int i=0;i<s.length();i++) count[s.charAt(i)-'a']++;
        int most=0;
        for (int i=1;i<26;i++) if(count[i]>count[most]) most=i;
        if(count[most]>(s.length()+1)/2) return "";
        char[] result=new char[s.length()];
        int p=0;
        while(count[most]>0) {
            result[p]=(char)('a'+most); p+=2; count[most]--;
        }
        for(int c=0;c<26;c++) while(count[c]>0) {
            if(p>=result.length) p=1;
            result[p]=(char)('a'+c); p+=2; count[c]--;
        }
        return new String(result);
    }
}
