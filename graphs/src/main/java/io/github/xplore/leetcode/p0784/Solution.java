package io.github.xplore.leetcode.p0784;

import java.util.*;
import java.math.*;

// Approach: backtracking over letter positions; toggle the case bit (XOR 32) at each letter and recurse.
// Time: O(n * 2^L), Space: O(n).
public class Solution {
    public List<String> letterCasePermutation(String text) {
        char[] chars=text.toCharArray();
        int letters=0;
        // Count letters (digits have character codes <= '9').
        for(char character:chars) if(character>'9') letters++;
        List<String> result=new ArrayList<>(1<<letters);
        generate(chars,0,result);
        return result;
    }
    private void generate(char[] chars,int pos,List<String> result) {
        // Skip digits to the next letter.
        while(pos<chars.length && chars[pos]<='9') pos++;
        if(pos==chars.length) { result.add(new String(chars)); return; }
        // Keep the letter as it is, then flip its case, recurse and flip back.
        generate(chars,pos+1,result);
        chars[pos]^=32;
        generate(chars,pos+1,result);
        chars[pos]^=32;
    }
}
