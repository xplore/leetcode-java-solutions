package io.github.xplore.leetcode.p0297;

import java.util.*;
import java.math.*;

// Approach: level-order (BFS) serialisation with '#' for null; deserialisation rebuilds the tree level by level with a queue.
// Time: O(n), Space: O(n).
import java.util.*;
public class Codec {
    public String serialize(TreeNode root) {
        StringBuilder result = new StringBuilder();
        LinkedList<TreeNode> pending = new LinkedList<>();
        pending.add(root);
        // Serialise: queue nodes including nulls.
        while (!pending.isEmpty()) {
            TreeNode node = pending.removeFirst();
            if (node == null) {
                result.append("#,");
            } else {
                result.append(node.val).append(',');
                pending.addLast(node.left);
                pending.addLast(node.right);
            }
        }
        return result.toString();
    }
    public TreeNode deserialize(String data) {
        // Deserialise: 'cursor' is the read position in the string.
        int[] cursor = {0};
        TreeNode root = read(data, cursor);
        if (root == null) return null;
        ArrayDeque<TreeNode> pending = new ArrayDeque<>();
        pending.add(root);
        // Attach the next two values as children of each queued node.
        while (!pending.isEmpty()) {
            TreeNode node = pending.remove();
            node.left = read(data, cursor);
            node.right = read(data, cursor);
            if (node.left != null) pending.add(node.left);
            if (node.right != null) pending.add(node.right);
        }
        return root;
    }
    // Read the next value (or '#') from the data.
    private TreeNode read(String data, int[] cursor) {
        int index = cursor[0];
        if (data.charAt(index) == '#') {
            cursor[0] += 2;
            return null;
        }
        int sign = 1;
        if (data.charAt(index) == '-') {
            sign = -1;
            index++;
        }
        int value = 0;
        while (data.charAt(index) != ',') value = value * 10 + data.charAt(index++) - '0';
        cursor[0] = index + 1;
        return new TreeNode(sign * value);
    }
}
