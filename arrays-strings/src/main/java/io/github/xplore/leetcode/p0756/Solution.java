package io.github.xplore.leetcode.p0756;

import java.util.*;
import java.math.*;

// Approach: DFS with memoisation of failed rows. Each row of the pyramid is packed in an int (3 bits per block); choices[pair] is a bitmask of allowed top blocks.
// Build the next row position by position, checking compatibility with the previously chosen block.
// Time: exponential in the worst case, Space: O(states).
public class Solution {
    private int[] choices = new int[64];
    private Set<Integer> failed = new HashSet<>();
    public boolean pyramidTransition(String bottom, List<String> allowed) {
        // choices[(left, right)] = bitmask of allowed blocks above that pair.
        for (String text : allowed)
            choices[(text.charAt(0)-'A') | ((text.charAt(1)-'A')<<3)] |= 1 << (text.charAt(2)-'A');
        int row = 0;
        // Pack the bottom row into an integer.
        for (int charIndex=0;charIndex<bottom.length();charIndex++) row |= (bottom.charAt(charIndex)-'A') << (3*charIndex);
        return solve(row,bottom.length());
    }
    private boolean solve(int row,int len) {
        // A single block on top: the pyramid is complete.
        if (len==1) return true;
        int key = row | (1 << (3*len));
        // This row was already shown to fail.
        if (failed.contains(key)) return false;
        if (build(row,len,0,0)) return true;
        failed.add(key);
        return false;
    }
    // Build the next row left to right.
    private boolean build(int row,int len,int pos,int next) {
        if (pos==len-1) return solve(next,len-1);
        int mask=choices[(row >>> (3*pos)) & 63];
        while (mask!=0) {
            int bit=mask & -mask;
            mask-=bit;
            int color=Integer.numberOfTrailingZeros(bit);
            // Check the new pair of the next row can itself be topped later.
            if (pos>0 && choices[((next >>> (3*(pos-1))) & 7) | (color<<3)]==0) continue;
            if (build(row,len,pos+1,next | (color << (3*pos)))) return true;
        }
        return false;
    }
}
