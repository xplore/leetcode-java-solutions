package io.github.xplore.leetcode.p0722;

import java.util.*;
import java.math.*;

// Approach: single scan with a flag for being inside a block comment; characters outside comments are collected into the current line.
// A line is output only when no block comment is open.
// Time: O(total characters), Space: O(total characters).
public class Solution {
 public List<String> removeComments(String[] source) {
  List<String> result=new ArrayList<>();
  StringBuilder line=new StringBuilder();boolean block=false;
  for(String text:source){
   for(int charIndex=0;charIndex<text.length();charIndex++){
    char character=text.charAt(charIndex);
    // Inside a block comment: look for the closing */.
    if(block){
     if(character=='*' && charIndex+1<text.length() && text.charAt(charIndex+1)=='/'){block=false;charIndex++;}
    // '//' starts a line comment: ignore the rest of the line.
    }else if(character=='/' && charIndex+1<text.length() && text.charAt(charIndex+1)=='/')break;
    // '/*' starts a block comment.
    else if(character=='/' && charIndex+1<text.length() && text.charAt(charIndex+1)=='*'){block=true;charIndex++;}
    else line.append(character);
   }
   // Line finished outside a comment: emit it.
   if(!block && line.length()>0){result.add(line.toString());line.setLength(0);}
  }
  return result;
 }
}
