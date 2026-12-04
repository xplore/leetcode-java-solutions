package io.github.xplore.leetcode.p0721;

import java.util.*;
import java.math.*;

public class Solution {
 public List<List<String>> accountsMerge(List<List<String>> accounts) {
  int[] parent=new int[accounts.size()];Arrays.fill(parent,-1);
  Map<String,Integer> owners=new HashMap<>();
  for(int i=0;i<accounts.size();i++){
   List<String> account=accounts.get(i);
   for(int j=1;j<account.size();j++){
    Integer owner=owners.putIfAbsent(account.get(j),i);
    if(owner==null)continue;
    int a=find(parent,i),b=find(parent,owner);
    if(a==b)continue;
    if(parent[a]>parent[b]){int temp=a;a=b;b=temp;}
    parent[a]+=parent[b];parent[b]=a;
   }
  }
  Map<Integer,List<String>> groups=new HashMap<>();
  for(Map.Entry<String,Integer> entry:owners.entrySet())
   groups.computeIfAbsent(find(parent,entry.getValue()),key->new ArrayList<>()).add(entry.getKey());
  List<List<String>> result=new ArrayList<>(groups.size());
  for(Map.Entry<Integer,List<String>> entry:groups.entrySet()){
   List<String> emails=entry.getValue();Collections.sort(emails);
   emails.add(0,accounts.get(entry.getKey()).get(0));result.add(emails);
  }
  return result;
 }
 private int find(int[] parent,int x){
  if(parent[x]<0)return x;
  return parent[x]=find(parent,parent[x]);
 }
}
