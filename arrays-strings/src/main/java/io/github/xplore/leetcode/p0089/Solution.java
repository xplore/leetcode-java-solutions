package io.github.xplore.leetcode.p0089;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public List<Integer> grayCode(int n) {
        int size = 1 << n;
        List<Integer> result = new ArrayList<>(size);
        for (int i = 0; i < size; i++) result.add(i ^ (i >>> 1));
        return result;
    }
}
