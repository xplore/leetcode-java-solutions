package io.github.xplore.leetcode.p0133;

/** Local equivalent of a LeetCode-provided type. */
public class Node { public int val; public java.util.List<Node> neighbors; public Node() {this(0);} public Node(int v) {val=v;neighbors=new java.util.ArrayList<>();} public Node(int v,java.util.ArrayList<Node> n) {val=v;neighbors=n;} }
