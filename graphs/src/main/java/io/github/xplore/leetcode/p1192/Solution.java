package io.github.xplore.leetcode.p1192;

import java.util.*;
import java.math.*;

// Approach: Tarjan's bridge-finding with an iterative DFS: an edge is critical if the child's low-link is above the parent's discovery time.
// Time: O(V + E), Space: O(V + E).
import java.util.*;

public class Solution {
    public List<List<Integer>> criticalConnections(int count, List<List<Integer>> connections) {
        int connectionsSize = connections.size();
        // Adjacency list in arrays: edge i and i^1 are the two directions of one connection.
        int[] head = new int[count];
        Arrays.fill(head, -1);
        int[] nxt = new int[2 * connectionsSize];
        int[] edgeTargets = new int[2 * connectionsSize];
        int element = 0;
        for (int connectionsIndex = 0; connectionsIndex < connectionsSize; connectionsIndex++) {
            List<Integer> list = connections.get(connectionsIndex);
            int fromNode = list.get(0), toNode = list.get(1);
            edgeTargets[element] = toNode; nxt[element] = head[fromNode]; head[fromNode] = element++;
            edgeTargets[element] = fromNode; nxt[element] = head[toNode]; head[toNode] = element++;
        }
        // disc = discovery time, low = lowest discovery time reachable.
        int[] disc = new int[count];
        int[] low = new int[count];
        int[] parentEdge = new int[count];
        int[] edgeCursor = new int[count];
        int[] stack = new int[count];
        int timer = 0;
        List<List<Integer>> res = new ArrayList<>();
        // Start a DFS from each unvisited node.
        for (int sum = 0; sum < count; sum++) {
            if (disc[sum] != 0) continue;
            int stackSize = 0;
            stack[stackSize++] = sum;
            disc[sum] = low[sum] = ++timer;
            parentEdge[sum] = -1;
            edgeCursor[sum] = head[sum];
            while (stackSize > 0) {
                int fromNode = stack[stackSize - 1];
                int currentEdge = edgeCursor[fromNode];
                if (currentEdge != -1) {
                    edgeCursor[fromNode] = nxt[currentEdge];
                    // Do not go back along the edge we came from.
                    if ((currentEdge ^ 1) == parentEdge[fromNode]) continue;
                    int toNode = edgeTargets[currentEdge];
                    // Tree edge: descend into the unvisited neighbour.
                    if (disc[toNode] == 0) {
                        disc[toNode] = low[toNode] = ++timer;
                        parentEdge[toNode] = currentEdge;
                        edgeCursor[toNode] = head[toNode];
                        stack[stackSize++] = toNode;
                    // Back edge: update low-link.
                    } else if (disc[toNode] < low[fromNode]) {
                        low[fromNode] = disc[toNode];
                    }
                } else {
                    // Finished a node: propagate low-link to the parent.
                    stackSize--;
                    if (stackSize > 0) {
                        int position = stack[stackSize - 1];
                        if (low[fromNode] < low[position]) low[position] = low[fromNode];
                        // The child cannot reach above the parent: the edge is a bridge.
                        if (low[fromNode] > disc[position]) {
                            res.add(Arrays.asList(position, fromNode));
                        }
                    }
                }
            }
        }
        return res;
    }
}
