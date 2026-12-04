package io.github.xplore.leetcode.p0355;

import java.util.*;
import java.math.*;

public class Twitter {
 private static class User {
  int[] ids=new int[10];
  long[] times=new long[10];
  int count,next;
  BitSet follows=new BitSet(501);
 }
 private final User[] users=new User[501];
 private long clock;
 public Twitter() {}
 private User user(int id){if(users[id]==null) users[id]=new User();return users[id];}
 public void postTweet(int userId,int tweetId){
  User u=user(userId);u.ids[u.next]=tweetId;u.times[u.next]=++clock;
  u.next=(u.next+1)%10;u.count=Math.min(10,u.count+1);
 }
 public List<Integer> getNewsFeed(int userId){
  User u=users[userId];
  List<Integer> result=new ArrayList<>(10);
  if(u==null)return result;
  PriorityQueue<long[]> heap=new PriorityQueue<>((a,b)->Long.compare(a[0],b[0]));
  collect(u,heap);
  for(int id=u.follows.nextSetBit(0);id>=0;id=u.follows.nextSetBit(id+1)){
   if(users[id]!=null)collect(users[id],heap);
  }
  while(!heap.isEmpty())result.add((int)heap.poll()[1]);
  Collections.reverse(result);return result;
 }
 private void collect(User u,PriorityQueue<long[]> heap){
  for(int offset=1;offset<=u.count;offset++){
   int index=(u.next-offset+10)%10;
   if(heap.size()==10 && u.times[index]<=heap.peek()[0])break;
   if(heap.size()==10)heap.poll();
   heap.offer(new long[]{u.times[index],u.ids[index]});
  }
 }
 public void follow(int followerId,int followeeId){
  if(followerId!=followeeId)user(followerId).follows.set(followeeId);
 }
 public void unfollow(int followerId,int followeeId){
  if(users[followerId]!=null)users[followerId].follows.clear(followeeId);
 }
}
