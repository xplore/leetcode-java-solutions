package io.github.xplore.leetcode.p0779;

import java.util.*;
import java.math.*;

// Approach: the k-th symbol equals the parity of the number of 1 bits in k-1.
// Time: O(1), Space: O(1).
public class Solution { public int kthGrammar(int row, int position) { return Integer.bitCount(position-1) & 1; } }
