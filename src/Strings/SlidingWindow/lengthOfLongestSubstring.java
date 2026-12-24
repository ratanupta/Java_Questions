package Strings.SlidingWindow;

import java.util.HashSet;
import java.util.Set;

public class lengthOfLongestSubstring {
    public static int lengthOfLongestSubstring(String s){
        Set<Character> set = new HashSet<>();
        int left = 0;
        int max = 0;

        for(int right = 0 ; right < s.length() ; right++){
            char c = s.charAt(right);
            //check if set contains duplicate char then this condition will remove
            while(set.contains(c)){
                set.remove(s.charAt(left));
                left++;
            }

            set.add(c);
            max = Math.max(max, right - left + 1);
        }
        return max;
    }
    public static void main(String[] args) {
        String s = "pwwkerebdfeww";
        int answer = lengthOfLongestSubstring(s);
        System.out.println(answer);
    }
}
