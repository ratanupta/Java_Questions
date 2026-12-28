package Strings.SlidingWindow;


import java.util.*;

public class SlidingWindowMaximum {

    public static int[] maxSlidingWindow(int[] nums, int k) {

        int n = nums.length;

        // Result array mein saari windows ke maximum store honge
        int[] result = new int[n - k + 1];

        // Deque mein array ke indexes store karenge
        Deque<Integer> deque = new ArrayDeque<>();

        // Result array ka index
        int index = 0;

        // Right pointer poore array par chalega
        for (int right = 0; right < n; right++) {

            // STEP 1: Check karo ki front wala index
            // current window se bahar toh nahi ho gaya
            if (!deque.isEmpty() &&
                    deque.peekFirst() <= right - k) {

                deque.removeFirst();
            }

            // STEP 2: Deque ke rear se chhote elements remove karo
            // Kyunki current element unse bada hai
            while (!deque.isEmpty() &&
                    nums[deque.peekLast()] <= nums[right]) {

                deque.removeLast();
            }

            // STEP 3: Current element ka index Deque mein add karo
            deque.addLast(right);

            // STEP 4: Jab window size k complete ho jaye
            if (right >= k - 1) {

                // Deque ke front par maximum element ka index hai
                result[index] = nums[deque.peekFirst()];

                index++;
            }
        }

        return result;
    }

    public static void main(String[] args) {

        // Input array
        int[] nums = {1, 3, -1, -3, 5, 3, 6, 7};

        // Window size
        int k = 3;

        // Method call
        int[] result = maxSlidingWindow(nums, k);

        // Output print karo
        System.out.println("Maximum of every window:");

        System.out.println(Arrays.toString(result));
    }
}
