package io.github.xplore.leetcode.p0630;

import java.util.*;
import java.math.*;

// Approach: greedy with a max-heap of durations. Sort courses by deadline, take each course, and if the deadline is exceeded drop the longest course so far.
// Note: written in a compact style on one line; the heap is hand-implemented in the array h with size sz.
// Time: O(n log n), Space: O(n).
import java.util.*; class Solution { int[] h; int sz; public int scheduleCourse(int[][] courses) { Arrays.sort(courses, (first, second) -> first[1] - second[1]); h = new int[courses.length + 1]; sz = 0; int target = 0; for (int[] course : courses) { target += course[0]; int toNode = course[0]; int index = sz++; while (index > 0) { int position = (index - 1) >> 1; if (h[position] >= toNode) break; h[index] = h[position]; index = position; } h[index] = toNode; if (target > course[1]) { target -= h[0]; int last = h[--sz]; index = 0; while (true) { int left = 2 * index + 1; if (left >= sz) break; if (left + 1 < sz && h[left + 1] > h[left]) left++; if (h[left] <= last) break; h[index] = h[left]; index = left; } h[index] = last; } } return sz; } }
