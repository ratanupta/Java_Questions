package Strings.SlidingWindow;

public class maxVowels {
    public static int maxVowels(String s, int k) {
        int windowVowels = 0;
        int maxVowels = 0;
        int count = 0;
        for(int i = 0 ; i < k ; i++){
            char ch = s.charAt(i);
            if(isVowel(ch)){
                windowVowels++;
            }
        }
        maxVowels = windowVowels;
        for(int right = k ; right < s.length() ; right++){
            char outGoing = s.charAt(right -k);
            if(isVowel(outGoing)){
                windowVowels--;
            }
            char incoming = s.charAt(right);
            if(isVowel(incoming)){
                windowVowels++;
            }

            maxVowels = Math.max(maxVowels , windowVowels);
        }
        return maxVowels;
    }

    public static boolean isVowel(char ch){
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
    }


    public static void main(String[] args) {

        String s = "abciiidef";

        int k = 3;

        int result = maxVowels(s, k);

        System.out.println("Maximum Subarray Sum: " + result);
    }
}
