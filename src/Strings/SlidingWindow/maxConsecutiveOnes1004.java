package Strings.SlidingWindow;

public class maxConsecutiveOnes1004 {
    public static int maxConsecutiveOnes(int[] nums , int k) {
        int left = 0;
        int right = 0 ;

        int maximum = 0;
        int zeroCounter = 0;
        for(right = 0 ; right < nums.length ; right++){
            if(nums[right] == 0){
                zeroCounter++;
            }

            while(zeroCounter > k){
                if(nums[left] == 0){
                    zeroCounter--;
                }
                left++;
            }

           int windowLength = right - left + 1;
            maximum = Math.max(maximum, windowLength);
        }
        return maximum;
    }
}
