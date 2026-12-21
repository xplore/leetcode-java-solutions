package io.github.xplore.leetcode.p0780;

import java.util.*;
import java.math.*;

// Approach: work backwards from the target; the larger coordinate must have been produced by adding the smaller one, so reduce it with modulo (Euclid-like).
// Time: O(log max), Space: O(1).
public class Solution {
    public boolean reachingPoints(int startX, int startY, int targetX, int targetY) {
        // Reverse the process: subtract the smaller from the larger (done in bulk with %).
        while (targetX > startX && targetY > startY && targetX != targetY) {
            if (targetX > targetY) {
                targetX %= targetY;
            } else {
                targetY %= targetX;
            }
        }
        // Check the remaining cases once one coordinate matches the start.
        if (targetX == startX && targetY == startY) {
            return true;
        }
        if (targetX == startX) {
            return targetY > startY && (targetY - startY) % targetX == 0;
        }
        if (targetY == startY) {
            return targetX > startX && (targetX - startX) % targetY == 0;
        }
        return false;
    }
}
