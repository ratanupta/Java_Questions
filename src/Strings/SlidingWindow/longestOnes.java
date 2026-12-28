package Strings.SlidingWindow;

public class longestOnes {
    public static int longest(int[] nums, int k) {
        int left = 0;
        int right = 0;
        int maximum = 0;
        int zeros = 0;
        for(right = 0 ; right < nums.length ; right++){
            if(nums[right] == 0){
                zeros++;
            }

            while(zeros > k){
                if(nums[left] == 0){
                    zeros--;
                }
                left++;
            }

            int length = right - left + 1;
            maximum = Math.max(length , maximum);
        }

        return maximum;
    }

    public static void main(String[] args) {
        int[] array = {1,1,1,0,0,0,1,1,1,1,0};
        int k = 2;

        int n = longest(array ,k);
        System.out.println(n);
    }
}
