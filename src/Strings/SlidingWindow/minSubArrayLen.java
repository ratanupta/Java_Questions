package Strings.SlidingWindow;

public class minSubArrayLen {
    public static int minSubArrayLens(int target, int[] nums){
        int left = 0;
        int right = 0;
        int minLength =  Integer.MAX_VALUE;
        int wS = 0;

        for(right = 0; right < nums.length; right++){
            wS = wS + nums[right];

            while (wS >= target){
                minLength = Math.min(minLength, right - left + 1);
                wS -= nums[left];
                left++;
            }
        }
        return  minLength == Integer.MAX_VALUE ? 0 : minLength;
    }

    public static void main(String[] args) {
        int[] array = {2,3,1,2,4,3};
        int ans = minSubArrayLens(7,array);
        System.out.println(ans);
    }
}


/*
209. Minimum Size Subarray Sum
Solved
Medium
Topics
premium lock icon
Companies
Given an array of positive integers nums and a positive integer target, return the minimal length of a subarray whose sum is greater than or equal to target. If there is no such subarray, return 0 instead.



Example 1:

Input: target = 7, nums = [2,3,1,2,4,3]
Output: 2
Explanation: The subarray [4,3] has the minimal length under the problem constraint.
Example 2:
 */