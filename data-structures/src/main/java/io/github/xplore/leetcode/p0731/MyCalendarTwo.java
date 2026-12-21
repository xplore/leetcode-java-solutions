package io.github.xplore.leetcode.p0731;

import java.util.*;
import java.math.*;

// Approach: TreeMap of booking counts at boundaries (a step function). A booking is rejected if any covered segment already has count 2.
// Otherwise increment the counts over the interval.
// Time: O(n) per book, Space: O(n).
public class MyCalendarTwo {
 private final TreeMap<Integer,Integer> segments=new TreeMap<>();
 public MyCalendarTwo(){segments.put(0,0);}
 public boolean book(int startTime,int endTime){
  // Count at the start; two bookings already means a third would overlap.
  int atStart=segments.floorEntry(startTime).getValue();
  if(atStart==2)return false;
  for(int count:segments.subMap(startTime,false,endTime,false).values())
   if(count==2)return false;
  // Count in effect at the end, so it can be restored after the interval.
  int atEnd=segments.floorEntry(endTime).getValue();
  segments.put(startTime,atStart);segments.putIfAbsent(endTime,atEnd);
  for(Map.Entry<Integer,Integer> entry:segments.subMap(startTime,true,endTime,false).entrySet())
   entry.setValue(entry.getValue()+1);
  return true;
 }
}
