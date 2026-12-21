package io.github.xplore.leetcode.p0721;

import java.util.*;
import java.math.*;

// Approach: union-find over accounts; the first account seen with an email owns it, later accounts with that email are merged with the owner.
// Finally group emails by root and sort them.
// Time: O(n log n), Space: O(n).
public class Solution {
 public List<List<String>> accountsMerge(List<List<String>> accounts) {
  int[] parent=new int[accounts.size()];Arrays.fill(parent,-1);
  Map<String,Integer> owners=new HashMap<>();
  for(int accountIndex=0;accountIndex<accounts.size();accountIndex++){
   List<String> account=accounts.get(accountIndex);
   for(int innerIndex=1;innerIndex<account.size();innerIndex++){
    // An email seen before: merge this account with its first owner.
    Integer owner=owners.putIfAbsent(account.get(innerIndex),accountIndex);
    if(owner==null)continue;
    int first=find(parent,accountIndex),second=find(parent,owner);
    if(first==second)continue;
    if(parent[first]>parent[second]){int temp=first;first=second;second=temp;}
    parent[first]+=parent[second];parent[second]=first;
   }
  }
  // Collect the emails of each merged group.
  Map<Integer,List<String>> groups=new HashMap<>();
  for(Map.Entry<String,Integer> entry:owners.entrySet())
   groups.computeIfAbsent(find(parent,entry.getValue()),key->new ArrayList<>()).add(entry.getKey());
  List<List<String>> result=new ArrayList<>(groups.size());
  for(Map.Entry<Integer,List<String>> entry:groups.entrySet()){
   // Sort the emails and put the name first.
   List<String> emails=entry.getValue();Collections.sort(emails);
   emails.add(0,accounts.get(entry.getKey()).get(0));result.add(emails);
  }
  return result;
 }
 private int find(int[] parent,int xCoordinate){
  if(parent[xCoordinate]<0)return xCoordinate;
  return parent[xCoordinate]=find(parent,parent[xCoordinate]);
 }
}
