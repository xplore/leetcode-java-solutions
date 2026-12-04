package io.github.xplore.leetcode.p0331;

import java.util.*;
import java.math.*;

public class Solution {
    public boolean isValidSerialization(String preorder) {
        int slots = 1;
        for (int index = 0; index < preorder.length();) {
            if (slots == 0) return false;
            slots--;
            if (preorder.charAt(index) != '#') slots += 2;
            while (index < preorder.length() && preorder.charAt(index) != ',') index++;
            index++;
        }
        return slots == 0;
    }
}
