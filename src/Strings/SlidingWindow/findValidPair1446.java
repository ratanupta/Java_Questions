package Strings.SlidingWindow;

import java.util.HashMap;
import java.util.Map;

public class findValidPair1446 {
    public String findValidPair(String s) {
        Map<Character , Integer > map = new HashMap<>();

        //this will store frequency
        for(int i = 0 ; i < s.length(); i++){
            char ch = s.charAt(i);
            map.put(ch , map.getOrDefault(ch , 0)+1);
        }

        //this will check adjacent conditions
        for(int i = 0 ; i < s.length()-1 ; i++){
            char firstChar = s.charAt(i);
            char secondChar = s.charAt(i+1);

            if(firstChar != secondChar && map.get(firstChar) == firstChar - '0' && map.get(secondChar) == secondChar - '0'){
                return ""+firstChar+secondChar;
            }
        }
        return "";
    }
}
