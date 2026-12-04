package io.github.xplore.leetcode.p0638;

import java.util.*;
import java.math.*;

public class Solution {
 public int shoppingOffers(List<Integer> price,List<List<Integer>> special,List<Integer> needs) {
  int n=price.size(),state=0;
  int[] prices=new int[n];
  for(int i=0;i<n;i++){prices[i]=price.get(i);state|=needs.get(i)<<(4*i);}
  List<int[]> offers=new ArrayList<>();
  for(List<Integer> offer:special){
   int mask=0,regular=0;boolean fits=true;
   for(int i=0;i<n;i++){
    int quantity=offer.get(i);
    if(quantity>needs.get(i)){fits=false;break;}
    mask|=quantity<<(4*i);regular+=quantity*prices[i];
   }
   if(fits && mask!=0 && offer.get(n)<regular)offers.add(new int[]{mask,offer.get(n)});
  }
  return solve(state,prices,offers,new HashMap<>());
 }
 private int solve(int state,int[] prices,List<int[]> offers,Map<Integer,Integer> memo){
  Integer cached=memo.get(state);if(cached!=null)return cached;
  int best=0;
  for(int i=0;i<prices.length;i++)best+=((state>>>(4*i))&15)*prices[i];
  for(int[] offer:offers){
   boolean fits=true;
   for(int i=0;i<prices.length;i++)
    if(((offer[0]>>>(4*i))&15)>((state>>>(4*i))&15)){fits=false;break;}
   if(fits)best=Math.min(best,offer[1]+solve(state-offer[0],prices,offers,memo));
  }
  memo.put(state,best);return best;
 }
}
