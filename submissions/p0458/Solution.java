// Approach: information theory. Each pig can show (minutesToTest / minutesToDie + 1) different outcomes, so pigs encode buckets in that base.
// Find the smallest number of pigs with base^pigs >= buckets.
// Time: O(log buckets), Space: O(1).
class Solution { public int poorPigs(int buckets,int minutesToDie,int minutesToTest){ long target=minutesToTest/minutesToDie+1,position=1; int pigs=0; while(position<buckets){position*=target;pigs++;} return pigs; } }