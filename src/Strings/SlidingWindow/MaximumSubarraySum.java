package Strings.SlidingWindow;

import java.util.HashMap;
import java.util.Map;


public class MaximumSubarraySum {

    public static long maximumSubarraySum(int[] nums, int k) {

        long windowSum = 0;
        long maxSum = 0;

        Map<Integer, Integer> map = new HashMap<>();

        // Traverse the array
        for (int right = 0; right < nums.length; right++) {

            // Add incoming element
            int incoming = nums[right];

            windowSum += incoming;

            map.put(incoming, map.getOrDefault(incoming, 0) + 1);

            // Remove outgoing element
            if (right >= k) {

                int outgoing = nums[right - k];

                windowSum -= outgoing;

                int count = map.get(outgoing);

                if (count == 1) {
                    map.remove(outgoing);
                } else {
                    map.put(outgoing, count - 1);
                }
            }

            // Check if all k elements are distinct
            if (right >= k - 1 && map.size() == k) {

                maxSum = Math.max(maxSum, windowSum);
            }
        }

        return maxSum;
    }

    public static void main(String[] args) {

        int[] nums = {9, 9, 9, 1, 2, 3};

        int k = 3;

        long result = maximumSubarraySum(nums, k);

        System.out.println("Maximum Subarray Sum: " + result);
    }
}


//public class maximumSubarraySum {
//
//    public long maximumSubarraySum(int[] nums, int k){
//        int windowSum = 0;
//        int maxSum = 0;
//        Map<Integer,Integer> map = new HashMap<>();
//
//        for(int right = 0; right < nums.length; right++){
//            int newElement = nums[right];
//            windowSum = windowSum + newElement;
//            map.put(windowSum,map.getOrDefault(newElement,0)+1);
//
//            // remove outgoing element
//            if(right >= k){
//                int outgoing = nums[right -k];
//                windowSum = windowSum - outgoing;
//
//                int count = map.get(outgoing);
//
//                if(count == 1){
//                   map.remove(outgoing);
//                }
//                else {
//                    map.put(outgoing,count-1);
//                }
//            }
//
//            if(right >= k && windowSum > maxSum){
//                maxSum = Math.max(maxSum,windowSum);
//            }
//        }
//        return maxSum;
//    }
//
////    public long maximumSubarraySum(int[] nums) {
////        HashSet<Integer> set = new HashSet<>();
////        int k = 3;
////        int windowSum = 0;
////        int maxSum = Integer.MIN_VALUE;
////        //sum krege first window ka
////        for(int i = 0 ; i < k ; i++){
////            windowSum += nums[i]; // first window ka sum
////            set.add(nums[i]); // one by one set mai unique element ko dal dega
////        }
////
////        //check krega ki koi duplicate elements hai y nahi
////
////        if(set.size() == k){
////            maxSum = windowSum;
////        }
////
////        // slide the window
////
////        for(int rightPointer = k ; rightPointer < nums.length ; rightPointer++){
////            //remove outgoing element
////            int outGoingElement = nums[rightPointer - k];
////
////            windowSum = windowSum - outGoingElement;
////            set.remove(outGoingElement);
////
////            //add incoming element
////
////            int incomingElement = nums[rightPointer];
////            windowSum = windowSum + incomingElement;
////            set.add(incomingElement);
////
////            if(set.size() == k){
////                maxSum = Math.max(maxSum, windowSum);
////            }
////
////        }
////        return maxSum;
////    }
//}
