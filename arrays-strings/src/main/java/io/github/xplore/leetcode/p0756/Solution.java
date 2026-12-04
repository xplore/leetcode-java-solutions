package io.github.xplore.leetcode.p0756;

import java.util.*;
import java.math.*;

public class Solution {
    private int[] choices = new int[64];
    private Set<Integer> failed = new HashSet<>();
    public boolean pyramidTransition(String bottom, List<String> allowed) {
        for (String s : allowed)
            choices[(s.charAt(0)-'A') | ((s.charAt(1)-'A')<<3)] |= 1 << (s.charAt(2)-'A');
        int row = 0;
        for (int i=0;i<bottom.length();i++) row |= (bottom.charAt(i)-'A') << (3*i);
        return solve(row,bottom.length());
    }
    private boolean solve(int row,int len) {
        if (len==1) return true;
        int key = row | (1 << (3*len));
        if (failed.contains(key)) return false;
        if (build(row,len,0,0)) return true;
        failed.add(key);
        return false;
    }
    private boolean build(int row,int len,int pos,int next) {
        if (pos==len-1) return solve(next,len-1);
        int mask=choices[(row >>> (3*pos)) & 63];
        while (mask!=0) {
            int bit=mask & -mask;
            mask-=bit;
            int color=Integer.numberOfTrailingZeros(bit);
            if (pos>0 && choices[((next >>> (3*(pos-1))) & 7) | (color<<3)]==0) continue;
            if (build(row,len,pos+1,next | (color << (3*pos)))) return true;
        }
        return false;
    }
}
