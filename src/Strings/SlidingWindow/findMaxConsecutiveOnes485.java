package Strings.SlidingWindow;

/*
Example 1:

Input: nums = [1,1,0,1,1,1]
Output: 3
Explanation: The first two digits or the last three digits are consecutive 1s. The maximum number of consecutive 1s is 3.
Example 2:

Input: nums = [1,0,1,1,0,1]
Output: 2
*/
public class findMaxConsecutiveOnes485 {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxCount = 0;
        int count = 0;

        for(int i = 0 ; i < nums.length ; i++){
            if(nums[i] == 0){
                count = 0;
            }
            else{
                if(nums[i] == 1){
                    count++;
                }
            }
            maxCount = Math.max(maxCount , count);
        }

        return maxCount;
    }
}
