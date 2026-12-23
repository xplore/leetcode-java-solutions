package io.github.xplore.leetcode.p1494;

import java.util.*;
import java.math.*;

// Approach: Bitmask DP over sets of finished courses. For each reachable set find the courses whose prerequisites are all finished.
// If at most k are available take them all, otherwise try every subset of exactly k of them for the next semester.
// Time: O(3^n) worst case, Space: O(2^n)
import java.util.*;

public class Solution {
    public int minNumberOfSemesters(int n, int[][] relations, int k) {
        int courseCount = n;
        int maxPerSemester = k;
        // prerequisiteMask[course] = bit set of courses that must be finished first
        int[] prerequisiteMask = new int[courseCount];
        for (int[] relation : relations) {
            prerequisiteMask[relation[1] - 1] |= 1 << (relation[0] - 1);
        }
        int fullMask = (1 << courseCount) - 1;
        int infinity = Integer.MAX_VALUE;
        // semesters[finishedMask] = fewest semesters to finish exactly this set
        int[] semesters = new int[fullMask + 1];
        Arrays.fill(semesters, infinity);
        semesters[0] = 0;
        for (int finishedMask = 0; finishedMask < fullMask; finishedMask++) {
            if (semesters[finishedMask] == infinity) {
                continue;
            }
            // courses not taken yet whose prerequisites are all done
            int availableMask = 0;
            for (int course = 0; course < courseCount; course++) {
                boolean alreadyDone = ((finishedMask >> course) & 1) == 1;
                if (!alreadyDone && (prerequisiteMask[course] & finishedMask) == prerequisiteMask[course]) {
                    availableMask |= 1 << course;
                }
            }
            int nextSemesterCount = semesters[finishedMask] + 1;
            if (Integer.bitCount(availableMask) <= maxPerSemester) {
                // everything available fits in one semester, so take it all
                int nextMask = finishedMask | availableMask;
                semesters[nextMask] = Math.min(semesters[nextMask], nextSemesterCount);
            } else {
                // too many choices: try every subset of exactly maxPerSemester courses
                for (int chosenMask = availableMask; chosenMask > 0; chosenMask = (chosenMask - 1) & availableMask) {
                    if (Integer.bitCount(chosenMask) == maxPerSemester) {
                        int nextMask = finishedMask | chosenMask;
                        semesters[nextMask] = Math.min(semesters[nextMask], nextSemesterCount);
                    }
                }
            }
        }
        return semesters[fullMask];
    }
}
