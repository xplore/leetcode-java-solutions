package io.github.xplore.leetcode.p0133;

import java.util.*;
import java.math.*;

// Approach: BFS over the graph with a map from original nodes to their copies.
// Time: O(V + E), Space: O(V).
import java.util.*;
public class Solution {
    public Node cloneGraph(Node node) {
        if (node == null) return null;
        Map<Node, Node> copies = new HashMap<>();
        ArrayDeque<Node> queue = new ArrayDeque<>();
        // Copy the start node and begin traversal.
        copies.put(node, new Node(node.val));
        queue.add(node);
        while (!queue.isEmpty()) {
            Node original = queue.remove();
            Node copy = copies.get(original);
            for (Node neighbor : original.neighbors) {
                // Create and queue the copy the first time a neighbour is seen.
                if (!copies.containsKey(neighbor)) {
                    copies.put(neighbor, new Node(neighbor.val));
                    queue.add(neighbor);
                }
                copy.neighbors.add(copies.get(neighbor));
            }
        }
        return copies.get(node);
    }
}
