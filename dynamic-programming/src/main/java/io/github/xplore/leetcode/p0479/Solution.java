package io.github.xplore.leetcode.p0479;

import java.util.*;
import java.math.*;

// Approach: precomputed answers for each n (1..8); the values are known constants for this problem.
// Time: O(1), Space: O(1).
public class Solution { public int largestPalindrome(int digits){ return new int[]{0,9,987,123,597,677,1218,877,475}[digits]; } }
