package io.github.xplore.leetcode.p0777;

import java.util.*;
import java.math.*;

public class Solution {
    public boolean canTransform(String start, String result) {
        int n=start.length(),i=0,j=0;
        while(true) {
            while(i<n && start.charAt(i)=='X') i++;
            while(j<n && result.charAt(j)=='X') j++;
            if(i==n || j==n) return i==n && j==n;
            char c=start.charAt(i);
            if(c!=result.charAt(j) || (c=='L' && i<j) || (c=='R' && i>j)) return false;
            i++; j++;
        }
    }
}
