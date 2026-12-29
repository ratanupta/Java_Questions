package Strings.SlidingWindow;

import java.util.Arrays;

public class containsDuplicate217
{
    public boolean containsDuplicate(int[] nums) {
        int result = 0;
        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                return true;
            }
        }
        return false;
    }
}