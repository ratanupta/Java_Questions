package Strings.SlidingWindow;

public class MaxConsecutiveCharacters1446 {
    public static int maxPower(String s) {
        int count = 1;
        int maxCount = 1 ;

        for(int i = 1 ; i < s.length() ; i++){
            if(s.charAt(i) == s.charAt(i-1)){
                count++;
            }
            else{
                count = 1;
            }
            maxCount = Math.max(count , maxCount);
        }
        return maxCount;
    }
    public static void main(String[] args) {
        String S = "abbcccddddeeeeedcba";
        int result = maxPower(S);
        System.out.println(result);
    }
}
