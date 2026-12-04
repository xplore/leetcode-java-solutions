package io.github.xplore.leetcode.p0399;

import java.util.*;
import java.math.*;

public class Solution {
 private int[] parent,size;
 private double[] weight;
 private int find(int x){
  if(parent[x]!=x){
   int old=parent[x];parent[x]=find(old);weight[x]*=weight[old];
  }
  return parent[x];
 }
 public double[] calcEquation(List<List<String>> equations,double[] values,List<List<String>> queries){
  Map<String,Integer> ids=new HashMap<>();
  for(List<String> pair:equations)for(String name:pair)
   if(!ids.containsKey(name))ids.put(name,ids.size());
  int n=ids.size();parent=new int[n];size=new int[n];weight=new double[n];
  for(int i=0;i<n;i++){parent[i]=i;size[i]=1;weight[i]=1;}
  for(int i=0;i<values.length;i++){
   int a=ids.get(equations.get(i).get(0)),b=ids.get(equations.get(i).get(1));
   int ra=find(a),rb=find(b);
   if(ra==rb)continue;
   double ratio=values[i]*weight[b]/weight[a];
   if(size[ra]<size[rb]){parent[ra]=rb;weight[ra]=ratio;size[rb]+=size[ra];}
   else{parent[rb]=ra;weight[rb]=1/ratio;size[ra]+=size[rb];}
  }
  double[] answer=new double[queries.size()];
  for(int i=0;i<answer.length;i++){
   Integer a=ids.get(queries.get(i).get(0)),b=ids.get(queries.get(i).get(1));
   answer[i]=a==null || b==null || find(a)!=find(b)?-1:weight[a]/weight[b];
  }
  return answer;
 }
}
