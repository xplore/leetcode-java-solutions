package io.github.xplore.leetcode.p1203;

import java.util.*;
import java.math.*;

// Approach: two topological sorts: one on groups (dependencies between groups) and one on items (dependencies inside a group). Items without a group get their own group.
// Time: O(n + m + edges), Space: O(n + m + edges).
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class Solution {
    public int[] sortItems(int count, int otherCount, int[] group, List<List<Integer>> beforeItems) {
        // Give every ungrouped item a unique group.
        int[] groupOf = group.clone();
        int groupCount = otherCount;

        for (int item = 0; item < count; item++) {
            if (groupOf[item] == -1) {
                groupOf[item] = groupCount++;
            }
        }

        List<List<Integer>> itemEdges = createLists(count);
        List<List<Integer>> groupEdges = createLists(groupCount);
        int[] itemIndegree = new int[count];
        int[] groupIndegree = new int[groupCount];

        // Same group: item-level edge; different groups: group-level edge.
        for (int item = 0; item < count; item++) {
            int targetGroup = groupOf[item];

            for (int prerequisite : beforeItems.get(item)) {
                int sourceGroup = groupOf[prerequisite];

                if (sourceGroup == targetGroup) {
                    itemEdges.get(prerequisite).add(item);
                    itemIndegree[item]++;
                } else {
                    groupEdges.get(sourceGroup).add(targetGroup);
                    groupIndegree[targetGroup]++;
                }
            }
        }

        // Order the groups; a cycle means no answer.
        List<Integer> groupOrder = topologicalSort(groupEdges, groupIndegree);
        if (groupOrder.size() != groupCount) {
            return new int[0];
        }

        // Order the items; a cycle means no answer.
        List<Integer> itemOrder = topologicalSort(itemEdges, itemIndegree);
        if (itemOrder.size() != count) {
            return new int[0];
        }

        // Output items group by group in topological order.
        List<List<Integer>> itemsByGroup = createLists(groupCount);
        for (int item : itemOrder) {
            itemsByGroup.get(groupOf[item]).add(item);
        }

        int[] result = new int[count];
        int index = 0;
        for (int groupId : groupOrder) {
            for (int item : itemsByGroup.get(groupId)) {
                result[index++] = item;
            }
        }
        return result;
    }

    private List<List<Integer>> createLists(int size) {
        List<List<Integer>> lists = new ArrayList<>(size);
        for (int index = 0; index < size; index++) {
            lists.add(new ArrayList<>());
        }
        return lists;
    }

    // Kahn's algorithm.
    private List<Integer> topologicalSort(List<List<Integer>> edges, int[] indegree) {
        Queue<Integer> ready = new ArrayDeque<>();
        for (int node = 0; node < indegree.length; node++) {
            if (indegree[node] == 0) {
                ready.add(node);
            }
        }

        List<Integer> order = new ArrayList<>(indegree.length);
        while (!ready.isEmpty()) {
            int node = ready.remove();
            order.add(node);

            for (int next : edges.get(node)) {
                if (--indegree[next] == 0) {
                    ready.add(next);
                }
            }
        }
        return order;
    }
}
