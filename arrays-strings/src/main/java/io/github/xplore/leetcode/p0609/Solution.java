package io.github.xplore.leetcode.p0609;

import java.util.*;
import java.math.*;

public class Solution {
 public List<List<String>> findDuplicate(String[] paths) {
  Map<String,List<String>> groups=new HashMap<>();
  for(String line:paths){
   int space=line.indexOf(' ');String directory=line.substring(0,space);
   int start=space+1;
   while(start<line.length()){
    int open=line.indexOf('(',start),close=line.indexOf(')',open);
    String content=line.substring(open+1,close);
    groups.computeIfAbsent(content,key->new ArrayList<>())
     .add(directory+"/"+line.substring(start,open));
    start=close+2;
   }
  }
  List<List<String>> result=new ArrayList<>();
  for(List<String> group:groups.values())if(group.size()>1)result.add(group);
  return result;
 }
}
