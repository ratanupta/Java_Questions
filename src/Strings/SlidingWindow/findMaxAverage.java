package Strings.SlidingWindow;

public class findMaxAverage {
    public double findMaxAverage(int[] nums , int k){
        int windowSum=0;
        for(int sum = 0 ; sum < k ; sum++){
            windowSum+=sum;
        }
        int maxSum = windowSum;
        for(int right = k ; right < nums.length ; right++){
            windowSum = windowSum - nums[right - k];
            windowSum = windowSum + nums[right];
            maxSum = Math.max(maxSum,windowSum);
        }
        return (double)maxSum/k;
    }
}
