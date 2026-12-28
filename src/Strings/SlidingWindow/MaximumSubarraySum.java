package Strings.SlidingWindow;

import java.util.HashMap;
import java.util.Map;


public class MaximumSubarraySum {

    public static long maximumSubarraySum(int[] nums, int k) {

        long windowSum = 0;
        long maxSum = 0;
        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i <k; i++){
            windowSum += nums[i];
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }

        if(map.size() == k){
            maxSum = windowSum;
        }

        for(int right = k ; right < nums.length ; right++){
            int out = nums[right -k];
            windowSum -= out;
            map.put(out , map.get(out)-1);
            if(map.get(out) == 0){
                map.remove(out);
            }

            int in = nums[right];
            windowSum += nums[right];
            map.put(nums[right],map.getOrDefault(in,0)+1);
            if(map.size() == k){
                maxSum = Math.max(maxSum,windowSum);
            }
        }

        return maxSum;
    }

    public static void main(String[] args) {

        int[] nums = {1,5,4,2,9,9,9};

        int k = 3;

        long result = maximumSubarraySum(nums, k);

        System.out.println("Maximum Subarray Sum: " + result);
    }
}

