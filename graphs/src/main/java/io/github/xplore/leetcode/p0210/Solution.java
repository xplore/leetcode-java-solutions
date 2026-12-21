package io.github.xplore.leetcode.p0210;

import java.util.*;
import java.math.*;

// Approach: topological sort (Kahn's algorithm); the order array doubles as the queue.
// If fewer than all courses are ordered there is a cycle, so return an empty array.
// Time: O(V + E), Space: O(V + E).
import java.util.Arrays;
public class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        // Adjacency list in arrays: head/next/destination; indegree counts prerequisites.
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
        int[] order = new int[numCourses];
        int read = 0, write = 0;
        // Courses with no prerequisites go first.
        for (int index = 0; index < numCourses; index++) if (indegree[index] == 0) order[write++] = index;
        while (read < write) {
            int course = order[read++];
            // Release courses that were waiting for this one.
            for (int edge = head[course]; edge != -1; edge = next[edge]) {
                if (--indegree[destination[edge]] == 0) order[write++] = destination[edge];
            }
        }
        // A cycle leaves some courses unordered.
        return write == numCourses ? order : new int[0];
    }
}
