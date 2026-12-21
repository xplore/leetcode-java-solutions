package io.github.xplore.leetcode.p0729;

import java.util.*;
import java.math.*;

// Approach: TreeMap from start to end of booked events; a new event conflicts if the previous event ends after its start, or the next starts before its end.
// Time: O(log n) per book, Space: O(n).
public class MyCalendar {
 private final TreeMap<Integer,Integer> events=new TreeMap<>();
 public MyCalendar() {}
 public boolean book(int startTime,int endTime){
  Map.Entry<Integer,Integer> before=events.floorEntry(startTime);
  if(before!=null && before.getValue()>startTime)return false;
  Integer next=events.ceilingKey(startTime);
  if(next!=null && next<endTime)return false;
  events.put(startTime,endTime);return true;
 }
}
