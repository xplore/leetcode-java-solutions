package io.github.xplore.leetcode.p0784;

import java.util.*;
import java.math.*;

public class Solution {
    public List<String> letterCasePermutation(String s) {
        char[] chars=s.toCharArray();
        int letters=0;
        for(char c:chars) if(c>'9') letters++;
        List<String> result=new ArrayList<>(1<<letters);
        generate(chars,0,result);
        return result;
    }
    private void generate(char[] chars,int pos,List<String> result) {
        while(pos<chars.length && chars[pos]<='9') pos++;
        if(pos==chars.length) { result.add(new String(chars)); return; }
        generate(chars,pos+1,result);
        chars[pos]^=32;
        generate(chars,pos+1,result);
        chars[pos]^=32;
    }
}
