package io.github.xplore.leetcode.p0722;

import java.util.*;
import java.math.*;

public class Solution {
 public List<String> removeComments(String[] source) {
  List<String> result=new ArrayList<>();
  StringBuilder line=new StringBuilder();boolean block=false;
  for(String text:source){
   for(int i=0;i<text.length();i++){
    char c=text.charAt(i);
    if(block){
     if(c=='*' && i+1<text.length() && text.charAt(i+1)=='/'){block=false;i++;}
    }else if(c=='/' && i+1<text.length() && text.charAt(i+1)=='/')break;
    else if(c=='/' && i+1<text.length() && text.charAt(i+1)=='*'){block=true;i++;}
    else line.append(c);
   }
   if(!block && line.length()>0){result.add(line.toString());line.setLength(0);}
  }
  return result;
 }
}
