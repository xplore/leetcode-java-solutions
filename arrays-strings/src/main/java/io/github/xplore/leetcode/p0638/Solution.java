package io.github.xplore.leetcode.p0638;

import java.util.*;
import java.math.*;

// Approach: memoised DFS over the remaining needs packed into one int (4 bits per item). Only useful special offers are kept
// (not larger than the needs and cheaper than regular prices). For each state try buying at regular price or applying each offer.
// Time: exponential in the worst case but small by constraints, Space: O(states).
public class Solution {
 public int shoppingOffers(List<Integer> price,List<List<Integer>> special,List<Integer> needs) {
  int priceSize=price.size(),state=0;
  int[] prices=new int[priceSize];
  // Pack the needs into one integer state.
  for(int priceIndex=0;priceIndex<priceSize;priceIndex++){prices[priceIndex]=price.get(priceIndex);state|=needs.get(priceIndex)<<(4*priceIndex);}
  List<int[]> offers=new ArrayList<>();
  for(List<Integer> offer:special){
   int mask=0,regular=0;boolean fits=true;
   for(int priceIndex=0;priceIndex<priceSize;priceIndex++){
    int quantity=offer.get(priceIndex);
    if(quantity>needs.get(priceIndex)){fits=false;break;}
    mask|=quantity<<(4*priceIndex);regular+=quantity*prices[priceIndex];
   }
   // Keep only offers cheaper than buying the items separately.
   if(fits && mask!=0 && offer.get(priceSize)<regular)offers.add(new int[]{mask,offer.get(priceSize)});
  }
  return solve(state,prices,offers,new HashMap<>());
 }
 private int solve(int state,int[] prices,List<int[]> offers,Map<Integer,Integer> memo){
  Integer cached=memo.get(state);if(cached!=null)return cached;
  int best=0;
  // Baseline: buy everything at regular price.
  for(int priceIndex=0;priceIndex<prices.length;priceIndex++)best+=((state>>>(4*priceIndex))&15)*prices[priceIndex];
  for(int[] offer:offers){
   boolean fits=true;
   for(int priceIndex=0;priceIndex<prices.length;priceIndex++)
    if(((offer[0]>>>(4*priceIndex))&15)>((state>>>(4*priceIndex))&15)){fits=false;break;}
   // Or use this offer if it does not exceed the needs.
   if(fits)best=Math.min(best,offer[1]+solve(state-offer[0],prices,offers,memo));
  }
  memo.put(state,best);return best;
 }
}
