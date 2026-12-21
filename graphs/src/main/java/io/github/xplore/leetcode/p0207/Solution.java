package io.github.xplore.leetcode.p0207;

import java.util.*;
import java.math.*;

// Approach: topological sort (Kahn's algorithm) over a graph stored in arrays (head/next/destination = adjacency list).
// If every course can be taken off the queue, there is no cycle.
// Time: O(V + E), Space: O(V + E).
import java.util.Arrays;
public class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // head[prerequisite] = first edge of that course; indegree[course] = unmet prerequisites.
        int[] head = new int[numCourses], indegree = new int[numCourses];
        Arrays.fill(head, -1);
        int[] next = new int[prerequisites.length], destination = new int[prerequisites.length];
        // Add the edge prerequisite -> course.
        for (int prerequisiteIndex = 0; prerequisiteIndex < prerequisites.length; prerequisiteIndex++) {
            int course = prerequisites[prerequisiteIndex][0], prerequisite = prerequisites[prerequisiteIndex][1];
            destination[prerequisiteIndex] = course;
            next[prerequisiteIndex] = head[prerequisite];
            head[prerequisite] = prerequisiteIndex;
            indegree[course]++;
        }
        // Queue starts with courses that have no prerequisites.
        int[] queue = new int[numCourses];
        int read = 0, write = 0;
        for (int index = 0; index < numCourses; index++) if (indegree[index] == 0) queue[write++] = index;
        // Take a course, 'complete' it, and free the courses depending on it.
        while (read < write) {
            int course = queue[read++];
            for (int edge = head[course]; edge != -1; edge = next[edge]) {
                if (--indegree[destination[edge]] == 0) queue[write++] = destination[edge];
            }
        }
        // All courses were processed iff there is no cycle.
        return write == numCourses;
    }
}
