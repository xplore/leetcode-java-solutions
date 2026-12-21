package io.github.xplore.leetcode.p0664;

import java.util.*;
import java.math.*;

// Approach: interval DP after compressing consecutive duplicates. memo[i][j] = turns to print s[i..j]; either print s[i] alone,
// or share a stroke with a later equal character.
// Note: written in a compact style on one line.
// Time: O(n^3), Space: O(n^2).
public class Solution { public int strangePrinter(String text) { char[] chars = new char[text.length()]; int size = 0; for (int charIndex = 0; charIndex < text.length(); charIndex++) { char character = text.charAt(charIndex); if (size == 0 || chars[size - 1] != character) chars[size++] = character; } int[][] memo = new int[size + 2][size + 2]; for (int index = size - 1; index >= 0; index--) { memo[index][index] = 1; for (int innerIndex = index + 1; innerIndex < size; innerIndex++) { int toNode = memo[index + 1][innerIndex] + 1; for (int thirdIndex = index + 1; thirdIndex <= innerIndex; thirdIndex++) { if (chars[thirdIndex] == chars[index]) { int width = memo[index + 1][thirdIndex - 1] + memo[thirdIndex][innerIndex]; if (width < toNode) toNode = width; } } memo[index][innerIndex] = toNode; } } return size == 0 ? 0 : memo[0][size - 1]; } }
