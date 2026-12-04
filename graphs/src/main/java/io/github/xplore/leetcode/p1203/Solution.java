package io.github.xplore.leetcode.p1203;

import java.util.*;
import java.math.*;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int[] groupOf = group.clone();
        int groupCount = m;

        for (int item = 0; item < n; item++) {
            if (groupOf[item] == -1) {
                groupOf[item] = groupCount++;
            }
        }

        List<List<Integer>> itemEdges = createLists(n);
        List<List<Integer>> groupEdges = createLists(groupCount);
        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[groupCount];

        for (int item = 0; item < n; item++) {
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

        List<Integer> groupOrder = topologicalSort(groupEdges, groupIndegree);
        if (groupOrder.size() != groupCount) {
            return new int[0];
        }

        List<Integer> itemOrder = topologicalSort(itemEdges, itemIndegree);
        if (itemOrder.size() != n) {
            return new int[0];
        }

        List<List<Integer>> itemsByGroup = createLists(groupCount);
        for (int item : itemOrder) {
            itemsByGroup.get(groupOf[item]).add(item);
        }

        int[] result = new int[n];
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
        for (int i = 0; i < size; i++) {
            lists.add(new ArrayList<>());
        }
        return lists;
    }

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
