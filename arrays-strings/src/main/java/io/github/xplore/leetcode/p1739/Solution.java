package io.github.xplore.leetcode.p1739;

import java.util.*;
import java.math.*;

// Approach: Build the largest complete staircase pyramid whose total fits in n, then add extra floor boxes
// one at a time; each new floor box in the next diagonal slot supports 1, 2, 3, ... extra boxes.
// Time: O(n^(1/3)), Space: O(1)
public class Solution {
    public int minimumBoxes(int n) {
        int boxCount = n;
        // Grow complete layers: layer k adds k(k+1)/2 boxes and uses that many floor boxes
        int layerCount = 0;
        long totalBoxes = 0;
        long floorBoxes = 0;
        while (true) {
            int nextLayer = layerCount + 1;
            long nextLayerSize = (long) nextLayer * (nextLayer + 1) / 2;
            if (totalBoxes + nextLayerSize > boxCount) {
                break;
            }
            layerCount = nextLayer;
            totalBoxes += nextLayerSize;
            floorBoxes = (long) layerCount * (layerCount + 1) / 2;
        }
        // Remaining boxes: each extra floor box k supports k boxes in total (itself plus k-1 above)
        long remainingBoxes = boxCount - totalBoxes;
        int extraSupport = 1;
        while (remainingBoxes > 0) {
            floorBoxes++;
            remainingBoxes -= extraSupport;
            extraSupport++;
        }
        // Final answer: number of boxes touching the floor
        return (int) floorBoxes;
    }
}
