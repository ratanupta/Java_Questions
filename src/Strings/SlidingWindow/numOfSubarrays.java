package Strings.SlidingWindow;

public class numOfSubarrays {


        public int numOfSubarrays(int[] arr, int k, int threshold) {

            int windowSum = 0;
            int count = 0;

            // Minimum sum required for a valid window
            int requiredSum = k * threshold;

            // Calculate first window sum
            for (int i = 0; i < k; i++) {
                windowSum += arr[i];
            }

            // Check first window
            if (windowSum >= requiredSum) {
                count++;
            }

            // Slide the window
            for (int right = k; right < arr.length; right++) {

                // Remove outgoing element
                windowSum -= arr[right - k];

                // Add incoming element
                windowSum += arr[right];

                // Check current window
                if (windowSum >= requiredSum) {
                    count++;
                }
            }

            return count;
        }
    }

