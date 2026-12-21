package io.github.xplore.leetcode.p0591;

import java.util.*;
import java.math.*;

// Approach: single scan with a stack (arrays of tag name positions). Handles <TAG>, </TAG> and CDATA sections; the content must be nested inside one valid outer tag.
// Note: written in a compact style on one line.
// Time: O(n), Space: O(n).
public class Solution{public boolean isValid(String text){int textLength=text.length();int[] tagStarts=new int[textLength/3+2];int[] tagEnds=new int[textLength/3+2];String openMarker="<!"+(char)91+"CDATA"+(char)91,closeMarker=""+(char)93+(char)93+">";int count=0;int index=0;while(index<textLength){if(count==0&&index>0)return false;if(text.startsWith(openMarker,index)){if(count==0)return false;int innerIndex=text.indexOf(closeMarker,index+9);if(innerIndex<0)return false;index=innerIndex+3;}else if(text.startsWith("</",index)){int innerIndex=text.indexOf('>',index);if(innerIndex<0||count==0)return false;int len=innerIndex-index-2;if(len!=tagEnds[count-1]-tagStarts[count-1]||!text.regionMatches(index+2,text,tagStarts[count-1],len))return false;count--;index=innerIndex+1;}else if(text.charAt(index)=='<'){int innerIndex=text.indexOf('>',index);if(innerIndex<0)return false;int len=innerIndex-index-1;if(len<1||len>9)return false;for(int charIndex=index+1;charIndex<innerIndex;charIndex++){char character=text.charAt(charIndex);if(character<'A'||character>'Z')return false;}tagStarts[count]=index+1;tagEnds[count]=innerIndex;count++;index=innerIndex+1;}else{if(count==0)return false;index++;}}return count==0&&textLength>0;}}
