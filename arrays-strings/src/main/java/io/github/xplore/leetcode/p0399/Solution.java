package io.github.xplore.leetcode.p0399;

import java.util.*;
import java.math.*;

// Approach: weighted union-find. weight[x] = value of x / value of its root.
// Each equation unites two variables; a query is answerable when both are in the same set and equals weight[a] / weight[b].
// Time: O((E + Q) * alpha(n)), Space: O(n).
public class Solution {
 private int[] parent,size;
 private double[] weight;
 // Find the root with path compression, multiplying weights along the path.
 private int find(int node){
  if(parent[node]!=node){
   int old=parent[node];parent[node]=find(old);weight[node]*=weight[old];
  }
  return parent[node];
 }
 public double[] calcEquation(List<List<String>> equations,double[] values,List<List<String>> queries){
  // Give every variable name an id.
  Map<String,Integer> ids=new HashMap<>();
  for(List<String> pair:equations)for(String name:pair)
   if(!ids.containsKey(name))ids.put(name,ids.size());
  int idsSize=ids.size();parent=new int[idsSize];size=new int[idsSize];weight=new double[idsSize];
  for(int idsIndex=0;idsIndex<idsSize;idsIndex++){parent[idsIndex]=idsIndex;size[idsIndex]=1;weight[idsIndex]=1;}
  for(int valueIndex=0;valueIndex<values.length;valueIndex++){
   int first=ids.get(equations.get(valueIndex).get(0)),second=ids.get(equations.get(valueIndex).get(1));
   int firstRoot=find(first),secondRoot=find(second);
   if(firstRoot==secondRoot)continue;
   // Merge by size, storing the ratio between the roots.
   double ratio=values[valueIndex]*weight[second]/weight[first];
   if(size[firstRoot]<size[secondRoot]){parent[firstRoot]=secondRoot;weight[firstRoot]=ratio;size[secondRoot]+=size[firstRoot];}
   else{parent[secondRoot]=firstRoot;weight[secondRoot]=1/ratio;size[firstRoot]+=size[secondRoot];}
  }
  double[] answer=new double[queries.size()];
  for(int answerIndex=0;answerIndex<answer.length;answerIndex++){
   Integer number=ids.get(queries.get(answerIndex).get(0)),otherNumber=ids.get(queries.get(answerIndex).get(1));
   // Unknown variable or different sets: -1.
   answer[answerIndex]=number==null || otherNumber==null || find(number)!=find(otherNumber)?-1:weight[number]/weight[otherNumber];
  }
  return answer;
 }
}
