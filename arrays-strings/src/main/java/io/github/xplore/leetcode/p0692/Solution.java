package io.github.xplore.leetcode.p0692;

import java.util.*;
import java.math.*;

// Approach: count frequencies, then keep a min-heap of size k ordered by (frequency, reverse alphabetical). The heap leaves the k best words, reversed at the end.
// Time: O(n log k), Space: O(n).
public class Solution {
 public List<String> topKFrequent(String[] words,int resultSize) {
  Map<String,Integer> counts=new HashMap<>();
  for(String word:words)counts.merge(word,1,Integer::sum);
  PriorityQueue<String> heap=new PriorityQueue<>((first,second)->{
   // Lower frequency first; for equal frequency the lexicographically larger word is worse.
   int comparison=Integer.compare(counts.get(first),counts.get(second));
   return comparison!=0?comparison:second.compareTo(first);
  });
  for(String word:counts.keySet()){
   // Keep only the k best words.
   heap.offer(word);if(heap.size()>resultSize)heap.poll();
  }
  List<String> result=new ArrayList<>(resultSize);
  while(!heap.isEmpty())result.add(heap.poll());
  Collections.reverse(result);return result;
 }
}
