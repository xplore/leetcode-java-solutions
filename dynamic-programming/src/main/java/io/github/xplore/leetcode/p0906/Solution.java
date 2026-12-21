package io.github.xplore.leetcode.p0906;

import java.util.*;
import java.math.*;

// Approach: generate every palindrome root up to 10^5 digits-halves (by mirroring), square it, and keep it if it lies in the range and is itself a palindrome.
// Note: written in a compact style on one line.
// Time: O(10^5 * log), Space: O(1).
public class Solution { private static boolean isPal(long xCoordinate) { long rev = 0, target = xCoordinate; while (target > 0) { rev = rev * 10 + target % 10; target /= 10; } return rev == xCoordinate; } public int superpalindromesInRange(String left, String right) { long otherLeft = Long.parseLong(left), otherRight = Long.parseLong(right); int count = 0; for (int height = 1; height < 100000; height++) { for (int target = 0; target < 2; target++) { long root = height; int xCoordinate = target == 0 ? height : height / 10; while (xCoordinate > 0) { root = root * 10 + xCoordinate % 10; xCoordinate /= 10; } if (root > 1000000000L) continue; long square = root * root; if (square > otherRight) continue; if (square >= otherLeft && isPal(square)) count++; } } return count; } }
