package Strings.SlidingWindow;

import java.util.HashMap;
import java.util.Map;

public class majorityElement169 {
    public int majorityElement(int[] nums) {
        HashMap<Integer , Integer > map = new HashMap<>();
        for(int i = 0 ; i < nums.length ; i++){
            map.put(nums[i] , map.getOrDefault(nums[i] , 0) +1);
        }

        for(Map.Entry<Integer , Integer> entry : map.entrySet()){
            int element = entry.getKey();
            int frequency = entry.getValue();

            if(frequency > nums.length/2){
                return element;
            }
        }

        return -1;
    }
}
