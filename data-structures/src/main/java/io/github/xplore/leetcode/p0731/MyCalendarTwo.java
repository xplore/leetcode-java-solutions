package io.github.xplore.leetcode.p0731;

import java.util.*;
import java.math.*;

public class MyCalendarTwo {
 private final TreeMap<Integer,Integer> segments=new TreeMap<>();
 public MyCalendarTwo(){segments.put(0,0);}
 public boolean book(int startTime,int endTime){
  int atStart=segments.floorEntry(startTime).getValue();
  if(atStart==2)return false;
  for(int count:segments.subMap(startTime,false,endTime,false).values())
   if(count==2)return false;
  int atEnd=segments.floorEntry(endTime).getValue();
  segments.put(startTime,atStart);segments.putIfAbsent(endTime,atEnd);
  for(Map.Entry<Integer,Integer> entry:segments.subMap(startTime,true,endTime,false).entrySet())
   entry.setValue(entry.getValue()+1);
  return true;
 }
}
