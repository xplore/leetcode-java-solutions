package io.github.xplore.leetcode.p0210;

import java.util.*;
import java.math.*;

import java.util.Arrays;
public class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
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
        int[] order = new int[numCourses];
        int read = 0, write = 0;
        for (int i = 0; i < numCourses; i++) if (indegree[i] == 0) order[write++] = i;
        while (read < write) {
            int course = order[read++];
            for (int edge = head[course]; edge != -1; edge = next[edge]) {
                if (--indegree[destination[edge]] == 0) order[write++] = destination[edge];
            }
        }
        return write == numCourses ? order : new int[0];
    }
}
