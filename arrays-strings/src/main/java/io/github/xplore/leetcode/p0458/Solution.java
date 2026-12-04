package io.github.xplore.leetcode.p0458;

import java.util.*;
import java.math.*;

public class Solution { public int poorPigs(int buckets,int minutesToDie,int minutesToTest){ long t=minutesToTest/minutesToDie+1,p=1; int r=0; while(p<buckets){p*=t;r++;} return r; } }
