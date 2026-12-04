package io.github.xplore.leetcode.p0427;

/** Local equivalent of a LeetCode-provided type. */
public class Node { public boolean val,isLeaf; public Node topLeft,topRight,bottomLeft,bottomRight; public Node() {} public Node(boolean v,boolean leaf) {val=v;isLeaf=leaf;} public Node(boolean v,boolean leaf,Node tl,Node tr,Node bl,Node br) {val=v;isLeaf=leaf;topLeft=tl;topRight=tr;bottomLeft=bl;bottomRight=br;} }
