package io.github.xplore.leetcode.p0472;

import java.util.*;
import java.math.*;

// Approach: build a trie (array-based) of all words; for each word run a DP over split points using the trie:
// memo[i] = prefix of length i can be formed from other words. A match covering the entire word at once is not counted.
// Note: written in a compact style on one line.
// Time: O(total length * L), Space: O(total length).
import java.util.*; class Solution { public List<String> findAllConcatenatedWordsInADict(String[] words){ int tot=1,maxLength=0; for(String word:words){tot+=word.length();maxLength=Math.max(maxLength,word.length());} int[] trie=new int[tot*26]; boolean[] isWordEnd=new boolean[tot]; int nodeCount=1; for(String word:words){ int node=0; for(int charIndex=0;charIndex<word.length();charIndex++){int letter=word.charAt(charIndex)-'a';int nextNode=trie[node*26+letter];if(nextNode==0){nextNode=nodeCount++;trie[node*26+letter]=nextNode;}node=nextNode;} isWordEnd[node]=true; } List<String> list=new ArrayList<>(); boolean[] memo=new boolean[maxLength+2]; for(String word:words){ int wordLength=word.length(); if(wordLength<2)continue; Arrays.fill(memo,0,wordLength+1,false); memo[0]=true; for(int index=0;index<wordLength&&!memo[wordLength];index++){ if(!memo[index])continue; int node=0; for(int wordIndex=index;wordIndex<wordLength;wordIndex++){ node=trie[node*26+word.charAt(wordIndex)-'a']; if(node==0)break; if(isWordEnd[node]&&(index>0||wordIndex<wordLength-1))memo[wordIndex+1]=true; } } if(memo[wordLength])list.add(word); } return list; } }
