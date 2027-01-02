package Strings.SlidingWindow;

import java.util.Arrays;

public class Permutation_in_String_567 {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }
        int[] freq1 = new int[26];
        int[] freq2 = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            freq1[s1.charAt(i) - 'a']++;
        }

        int k = s1.length();

        for (int i = 0; i < k; i++) {
            freq2[s2.charAt(i) - 'a']++;
        }

        if (Arrays.equals(freq1, freq2)) {
            return true;
        }
        // new and old window shrink
        for (int right = k; right < s2.length(); right++) {

            char outGoing = s2.charAt(right - k);
            freq2[outGoing - 'a']--;

            char income = s2.charAt(right);
            freq2[income - 'a']++;

            if (Arrays.equals(freq1, freq2)) {
                return true;
            }
        }
        return false;
    }
}
