package io.github.xplore.leetcode.p0692;

import java.util.*;
import java.math.*;

public class Solution {
 public List<String> topKFrequent(String[] words,int k) {
  Map<String,Integer> counts=new HashMap<>();
  for(String word:words)counts.merge(word,1,Integer::sum);
  PriorityQueue<String> heap=new PriorityQueue<>((a,b)->{
   int comparison=Integer.compare(counts.get(a),counts.get(b));
   return comparison!=0?comparison:b.compareTo(a);
  });
  for(String word:counts.keySet()){
   heap.offer(word);if(heap.size()>k)heap.poll();
  }
  List<String> result=new ArrayList<>(k);
  while(!heap.isEmpty())result.add(heap.poll());
  Collections.reverse(result);return result;
 }
}
