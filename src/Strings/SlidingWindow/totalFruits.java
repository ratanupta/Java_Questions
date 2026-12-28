package Strings.SlidingWindow;

import java.util.HashMap;
import java.util.HashSet;

public class totalFruits {
    public static int totalFruits(int[] fruits , int k){
        int left = 0;
        int right = 0;
        int maxLength = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(right = 0 ; right < fruits.length ; right++){
            map.put(fruits[right], map.getOrDefault(fruits[right], 0)+1);
            while(map.size() > k){
                int outGoing = fruits[left];
                map.put(outGoing , map.get(outGoing) - 1);
                if(map.get(outGoing) == 0){
                    map.remove(outGoing);
                }
                left++;
            }

            int winLength = right - left + 1 ;
            maxLength = Math.max(maxLength, winLength);
        }
        return maxLength;
    }
}
