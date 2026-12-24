package Strings.SlidingWindow;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/*
Input: arr[] = [-8, 2, 3, -6, 10] , k = 2
Output: [-8, 0, -6, -6]
Explanation:
Window [-8, 2] First negative integer is -8.
Window [2, 3] No negative integers, output is 0.
Window [3, -6] First negative integer is -6.
Window [-6, 10] First negative integer is -6.
Input: arr[] = [12, -1, -7, 8, -15, 30, 16, 28] , k = 3
Output: [-1, -1, -7, -15, -15, 0]
Explanation:
Window [12, -1, -7] First negative integer is -1.
Window [-1, -7, 8] First negative integer is -1.
Window [-7, 8, -15] First negative integer is -7.
Window [8, -15, 30] First negative integer is -15.
Window [-15, 30, 16] First negative integer is -15.
Window [30, 16, 28] No negative integers, output is 0.
Input: arr[] = [12, 1, 3, 5] , k = 3
Output: [0, 0]
Explanation:
Window [12, 1, 3] No negative integers, output is 0.
Window [1, 3, 5] No negative integers, output is 0.
 */
public class firstNegInt {
    static List<Integer> firstNegInt(int[] arr, int k) {
            // Har window ka pehla negative number store karne ke liye List
            List<Integer> list = new ArrayList<>();
            // Queue mein negative elements ki VALUE nahi, unke INDEX store honge
            Queue<Integer> q = new LinkedList<>();
            int n = arr.length;
            // STEP 1: Pehli window ke elements check karo (index 0 se k-1 tak)
            for (int i = 0; i < k; i++) {
                // Agar current element negative hai
                if (arr[i] < 0) {
                    // Toh uska index Queue mein add kar do
                    q.add(i);
                }
            }
            // STEP 2: Pehli window ka pehla negative number nikalo
            if (!q.isEmpty()) {
                // Queue ke front par pehle negative number ka index milega
                // Us index se Array ki actual value nikal kar List mein add karo
                list.add(arr[q.peek()]);
            } else {

                // Agar window mein koi negative number nahi hai toh 0 add karo
                list.add(0);
            }

            // STEP 3: Ab window ko ek-ek position aage slide karo
            // right incoming element ka index hai

            for (int right = k; right < n; right++) {

                // Jo element window se bahar ja raha hai uska index nikalo
                int out = right - k;

                // STEP 4: Check karo ki bahar jaane wala element negative tha ya nahi
                // Agar Queue ka pehla index outgoing index ke equal hai
                // Toh us index ko Queue se remove kar do

                if (!q.isEmpty() && q.peek() == out) {

                    q.poll(); // Queue ka pehla index remove karo
                }

                // STEP 5: Naye aane wale element ko check karo
                // Agar incoming element negative hai toh uska index Queue mein add karo

                if (arr[right] < 0) {

                    q.add(right);
                }

                // STEP 6: Current window ka pehla negative number nikalo

                if (!q.isEmpty()) {

                    // Queue ke front par pehle negative element ka index hai
                    // Us index ki actual value List mein add karo
                    list.add(arr[q.peek()]);

                } else {

                    // Agar current window mein koi negative number nahi hai
                    // Toh answer mein 0 add karo
                    list.add(0);
                }
            }

            // Sabhi windows ke answers return kar do
            return list;
        }
    }

