package io.github.xplore.leetcode.p0297;

import java.util.*;
import java.math.*;

import java.util.*;
public class Codec {
    public String serialize(TreeNode root) {
        StringBuilder result = new StringBuilder();
        LinkedList<TreeNode> pending = new LinkedList<>();
        pending.add(root);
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
        int[] cursor = {0};
        TreeNode root = read(data, cursor);
        if (root == null) return null;
        ArrayDeque<TreeNode> pending = new ArrayDeque<>();
        pending.add(root);
        while (!pending.isEmpty()) {
            TreeNode node = pending.remove();
            node.left = read(data, cursor);
            node.right = read(data, cursor);
            if (node.left != null) pending.add(node.left);
            if (node.right != null) pending.add(node.right);
        }
        return root;
    }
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
