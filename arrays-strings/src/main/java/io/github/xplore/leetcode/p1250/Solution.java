package io.github.xplore.leetcode.p1250;

import java.util.*;
import java.math.*;

public class Solution {
    public boolean isGoodArray(int[] nums) {
        int g = 0;
        for (int x : nums) {
            int a = g;
            int b = x;
            while (b != 0) {
                int t = a % b;
                a = b;
                b = t;
            }
            g = a;
            if (g == 1) {
                return true;
            }
        }
        return g == 1;
    }
}
