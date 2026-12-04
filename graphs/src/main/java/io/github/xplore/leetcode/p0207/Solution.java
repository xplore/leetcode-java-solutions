package io.github.xplore.leetcode.p0207;

import java.util.*;
import java.math.*;

import java.util.Arrays;
public class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] head = new int[numCourses], indegree = new int[numCourses];
        Arrays.fill(head, -1);
        int[] next = new int[prerequisites.length], destination = new int[prerequisites.length];
        for (int i = 0; i < prerequisites.length; i++) {
            int course = prerequisites[i][0], prerequisite = prerequisites[i][1];
            destination[i] = course;
            next[i] = head[prerequisite];
            head[prerequisite] = i;
            indegree[course]++;
        }
        int[] queue = new int[numCourses];
        int read = 0, write = 0;
        for (int i = 0; i < numCourses; i++) if (indegree[i] == 0) queue[write++] = i;
        while (read < write) {
            int course = queue[read++];
            for (int edge = head[course]; edge != -1; edge = next[edge]) {
                if (--indegree[destination[edge]] == 0) queue[write++] = destination[edge];
            }
        }
        return write == numCourses;
    }
}
