package io.github.xplore.leetcode.p0679;

import java.util.*;
import java.math.*;

// Approach: backtracking. Repeatedly pick two numbers, combine them with each operation (+, -, reversed -, *, /, reversed /), and recurse on the smaller list.
// Success if the last number is 24 (within a small tolerance).
// Note: written in a compact style on one line.
// Time: O(1) (fixed 4 cards), Space: O(1).
public class Solution { public boolean judgePoint24(int[] cards) { double[] first = new double[4]; for (int index = 0; index < 4; index++) first[index] = cards[index]; return solve(first, 4); } private boolean solve(double[] first, int count) { if (count == 1) return Math.abs(first[0] - 24) < 1e-6; for (int index = 0; index < count; index++) { for (int innerIndex = index + 1; innerIndex < count; innerIndex++) { double ratio = first[index], value = first[innerIndex]; first[innerIndex] = first[count - 1]; for (int other = 0; other < 6; other++) { double otherRatio; if (other == 0) otherRatio = ratio + value; else if (other == 1) otherRatio = ratio - value; else if (other == 2) otherRatio = value - ratio; else if (other == 3) otherRatio = ratio * value; else if (other == 4) { if (Math.abs(value) < 1e-9) continue; otherRatio = ratio / value; } else { if (Math.abs(ratio) < 1e-9) continue; otherRatio = value / ratio; } first[index] = otherRatio; if (solve(first, count - 1)) return true; } first[index] = ratio; first[innerIndex] = value; } } return false; } }
