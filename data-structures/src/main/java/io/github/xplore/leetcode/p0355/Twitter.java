package io.github.xplore.leetcode.p0355;

import java.util.*;
import java.math.*;

// Approach: each user keeps a ring buffer of their latest 10 tweets with timestamps and a bitset of followees.
// The news feed merges the buffers of the user and followees using a min-heap of size 10.
// Time: O(f * 10 log 10) per feed, Space: O(users + tweets).
public class Twitter {
 private static class User {
  // Ring buffer of the user's last 10 tweets and their times.
  int[] ids=new int[10];
  long[] times=new long[10];
  int count,next;
  // Followees as a bitset.
  BitSet follows=new BitSet(501);
 }
 private final User[] users=new User[501];
 private long clock;
 public Twitter() {}
 // Lazily create a user.
 private User user(int identifier){if(users[identifier]==null) users[identifier]=new User();return users[identifier];}
 public void postTweet(int userId,int tweetId){
  User otherUser=user(userId);otherUser.ids[otherUser.next]=tweetId;otherUser.times[otherUser.next]=++clock;
  otherUser.next=(otherUser.next+1)%10;otherUser.count=Math.min(10,otherUser.count+1);
 }
 public List<Integer> getNewsFeed(int userId){
  User otherUser=users[userId];
  List<Integer> result=new ArrayList<>(10);
  if(otherUser==null)return result;
  // Min-heap of (time, tweetId) keeping the 10 newest.
  PriorityQueue<long[]> heap=new PriorityQueue<>((first,second)->Long.compare(first[0],second[0]));
  collect(otherUser,heap);
  for(int identifier=otherUser.follows.nextSetBit(0);identifier>=0;identifier=otherUser.follows.nextSetBit(identifier+1)){
   if(users[identifier]!=null)collect(users[identifier],heap);
  }
  while(!heap.isEmpty())result.add((int)heap.poll()[1]);
  // The heap yields oldest first, so reverse.
  Collections.reverse(result);return result;
 }
 // Add the user's newest tweets to the heap, stopping early when they are older than everything in a full heap.
 private void collect(User otherUser,PriorityQueue<long[]> heap){
  for(int offset=1;offset<=otherUser.count;offset++){
   int index=(otherUser.next-offset+10)%10;
   if(heap.size()==10 && otherUser.times[index]<=heap.peek()[0])break;
   if(heap.size()==10)heap.poll();
   heap.offer(new long[]{otherUser.times[index],otherUser.ids[index]});
  }
 }
 public void follow(int followerId,int followeeId){
  if(followerId!=followeeId)user(followerId).follows.set(followeeId);
 }
 public void unfollow(int followerId,int followeeId){
  if(users[followerId]!=null)users[followerId].follows.clear(followeeId);
 }
}
