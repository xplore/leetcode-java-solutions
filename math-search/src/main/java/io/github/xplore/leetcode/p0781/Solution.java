package io.github.xplore.leetcode.p0781;

import java.util.*;
import java.math.*;

public class Solution {
    public int numRabbits(int[] answers) {
        int[] remaining = new int[1000];
        int total=0;
        for(int a:answers) {
            if(remaining[a]==0) { total+=a+1; remaining[a]=a; }
            else remaining[a]--;
        }
        return total;
    }
}
