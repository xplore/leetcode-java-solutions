package io.github.xplore.leetcode.p0729;

import java.util.*;
import java.math.*;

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
