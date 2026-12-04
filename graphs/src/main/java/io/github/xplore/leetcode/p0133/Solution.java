package io.github.xplore.leetcode.p0133;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public Node cloneGraph(Node node) {
        if (node == null) return null;
        Map<Node, Node> copies = new HashMap<>();
        ArrayDeque<Node> queue = new ArrayDeque<>();
        copies.put(node, new Node(node.val));
        queue.add(node);
        while (!queue.isEmpty()) {
            Node original = queue.remove();
            Node copy = copies.get(original);
            for (Node neighbor : original.neighbors) {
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
