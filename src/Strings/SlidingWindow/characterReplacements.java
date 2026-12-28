package Strings.SlidingWindow;

public class characterReplacements {
    public int characterReplacement(String s, int k) {


                int left = 0;//starting point
                int maxLength = 0; // longest valid window ak size
                int maxFreq = 0; // char ki maximum frequency
                int[] freq = new int[26]; // frequency arry

                for(int right = 0 ; right < s.length() ; right++){

                    char ch = s.charAt(right);
                    freq[ch - 'A']++;
                    maxFreq = Math.max(maxFreq , freq[ch - 'A']);
                    int wL = right - left + 1;
                    if(wL - maxFreq > k){
                        freq[s.charAt(left) - 'A']--;
                        left++;
                    }

                    maxLength = Math.max(right - left + 1 , maxLength);

                }

                return maxLength;
    }
}


