package Strings.SlidingWindow;

import java.util.HashSet;

public class longestConsecutive128 {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        int max = 0;

        for (int num : set) {//checking starting point of the number
            if (!set.contains(num - 1)) {
                int current = num;
                int count = 0;
                while (set.contains(current)) {
                    count++;
                    current++;
                }
                max = Math.max(max, count);
            }
        }
        return max;
    }
}
