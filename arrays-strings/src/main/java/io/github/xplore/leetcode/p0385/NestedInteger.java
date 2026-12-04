package io.github.xplore.leetcode.p0385;

/** Local equivalent of a LeetCode-provided type. */
public class NestedInteger {
    private Integer value;
    private java.util.List<NestedInteger> list;
    public NestedInteger() { list = new java.util.ArrayList<>(); }
    public NestedInteger(int value) { this.value=value; }
    public boolean isInteger() { return value != null; }
    public Integer getInteger() { return value; }
    public void setInteger(int value) { this.value=value; this.list=null; }
    public void add(NestedInteger child) { if (list==null) { list=new java.util.ArrayList<>(); value=null; } list.add(child); }
    public java.util.List<NestedInteger> getList() { return list; }
}
