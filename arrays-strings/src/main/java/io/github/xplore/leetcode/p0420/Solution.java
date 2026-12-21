package io.github.xplore.leetcode.p0420;

import java.util.*;
import java.math.*;

// Approach: count missing character types, runs of 3+ repeated characters, and how many deletions can reduce replacements (runs with length mod 3 = 0 first, then 1, then 2).
// Note: this solution is written in a compact style on one line.
// Time: O(n), Space: O(1).
public class Solution { public int strongPasswordChecker(String text){ int textLength=text.length(),rep=0,one=0,two=0; boolean hasLower=false,hasUpper=false,hasDigit=false; for(int textIndex=0;textIndex<textLength;textIndex++){char character=text.charAt(textIndex);if(character>='a'&&character<='z')hasLower=true;else if(character>='A'&&character<='Z')hasUpper=true;else if(character>='0'&&character<='9')hasDigit=true;} int middle=(hasLower?0:1)+(hasUpper?0:1)+(hasDigit?0:1); for(int textIndex=0;textIndex<textLength;){int innerIndex=textIndex;while(innerIndex<textLength&&text.charAt(innerIndex)==text.charAt(textIndex))innerIndex++;int left=innerIndex-textIndex;if(left>=3){rep+=left/3;if(left%3==0)one++;else if(left%3==1)two++;}textIndex=innerIndex;} if(textLength<6)return Math.max(6-textLength,middle); if(textLength<=20)return Math.max(rep,middle); int del=textLength-20; rep-=Math.min(del,one); rep-=Math.min(Math.max(del-one,0),two*2)/2; rep-=Math.max(del-one-2*two,0)/3; return del+Math.max(middle,rep); } }
